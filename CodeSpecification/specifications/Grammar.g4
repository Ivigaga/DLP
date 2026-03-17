grammar Grammar;

import Tokenizer;

@header {
	import ast.*;
	import ast.type.*;
	import ast.sentence.*;
	import ast.expression.*;
	import ast.definition.*;
}

program returns [Program ast] locals [List<String> idents=new ArrayList<String>(), List<Feature> features=new ArrayList<Feature>(), Global gl=null;]
	: 'class' name=IDENT ';' (g=global {$gl=$g.ast;})? 'create' (method=IDENT';' {$idents.add($method.text);})+ (feature {$features.add($feature.ast);})+ 'end' run EOF {$ast=new Program($name.text,$gl,$idents,$features,$run.ast);}
	;

global returns [Global ast] locals [List<DefTuple> tuples=new ArrayList<DefTuple>(), List<DefVariable> variables=new ArrayList<DefVariable>();]
	: 'global' {$ast=new Global($tuples,$variables); }
	| 'global' 'types' (declaracion_tupla {$tuples.add($declaracion_tupla.ast);})* {$ast=new Global($tuples,$variables );}
	| 'global' 'vars' (definicion_variable {$variables.addAll($definicion_variable.ast);})* {$ast=new Global($tuples,$variables );}
	| 'global' 'types' (declaracion_tupla {$tuples.add($declaracion_tupla.ast);})* 'vars' (definicion_variable {$variables.addAll($definicion_variable.ast);})* {$ast=new Global($tuples,$variables );}
	;

declaracion_tupla returns [DefTuple ast] locals [List<DefField> fields=new ArrayList<DefField>();]
	: 'deftuple' i1=IDENT 'as' (i2=IDENT ':' tipo ';' {$fields.add(new DefField($i2.text, $tipo.ast));})* 'end' {$ast=new DefTuple($i1.text,$fields);}
	;
	
tipo returns [Type ast]
	: ni='INTEGER' {$ast=new IntType();  $ast.updatePositions($ni);} 
	| nc='CHARACTER' {$ast=new CharType();  $ast.updatePositions($nc);}
	| nd='DOUBLE' {$ast=new FloatType();  $ast.updatePositions($nd);}
	| nt=IDENT {$ast=new TupleType($nt.text);$ast.updatePositions($nt);}
	| '[' INT_CONSTANT  ']' tipo {$ast=new ArrayType($INT_CONSTANT, $tipo.ast);}
	;
	
definicion_variable returns [List<DefVariable> ast=new ArrayList<DefVariable>()]
	: varListIdents ':' tipo ';'{for (int i=0; i<$varListIdents.ast.size();i++) 
		$ast.add(new DefVariable($varListIdents.ast.get(i),$tipo.ast));}
	;

varListIdents returns [List<String> ast=new ArrayList<String>()]
	: i1=IDENT{$ast.add($i1.text);} (',' i2=IDENT {$ast.add($i2.text);})*
	;

feature returns [Feature ast] locals [List<DefVariable> params=new ArrayList<DefVariable>(), Type returnType=new VoidType(), List<DefVariable> variables=new ArrayList<DefVariable>(), List<Sentence> body=new ArrayList<Sentence>();]
	: 'feature' name=IDENT ('(' v1=IDENT ':' t1=tipo {$params.add(new DefVariable($v1.text,$t1.ast));} (',' v2=IDENT ':' t2=tipo {$params.add(new DefVariable($v2.text,$t2.ast));})* ')')? (':' t3=tipo {$returnType=$t3.ast;})? 'is' (local {$variables=$local.ast;})? 'do' (sentencia {$body.add($sentencia.ast);})* 'end' 
		{$ast=new Feature($name.text,$params,$returnType,$variables,$body); $ast.updatePositions($name);}
	;
	
local returns [List<DefVariable> ast=new ArrayList<DefVariable>()]
	: 'local' (variable=definicion_variable {$ast.addAll($variable.ast);})+
	;
	
sentencia returns [Sentence ast] locals [List<Expression> arguments=new ArrayList<Expression>(), List<Assignment> assigments=new ArrayList<Assignment>(), List<Sentence> body=new ArrayList<Sentence>(), List<Sentence> elseBody=new ArrayList<Sentence>(); ]
	: print='print' (arg {$arguments=$arg.ast;})? ';' {$ast=new Print($arguments);$ast.updatePositions($print);}
	| println='println' (arg {$arguments=$arg.ast;})? ';' {$ast=new Println($arguments);$ast.updatePositions($println);}
	| 'read' arg ';' {$ast=new Read($arg.ast);}
	| asignacion {$ast=$asignacion.ast;}
	| 'if'  expr 'then'  (sentencia {$body.add($sentencia.ast);})+ 'end' {$ast=new If($expr.ast,$body,$elseBody);}
	| 'if'  expr  'then' (s1=sentencia {$body.add($s1.ast);})+ 'else'  (s2=sentencia {$elseBody.add($s2.ast);})+ 'end' {$ast=new If($expr.ast,$body,$elseBody);}
	| 'from' (asignacion {$assigments.add($asignacion.ast);})+ 'until' expr 'loop' (sentencia {$body.add($sentencia.ast);})+ 'end' {$ast=new Until($assigments,$expr.ast,$body);}
	| 'until' expr 'loop' (sentencia {$body.add($sentencia.ast);})+ 'end' {$ast=new Until($assigments,$expr.ast,$body);}
	|  name=IDENT '(' arg? ')' ';' {$ast=new ProcInvocation($name.text,($ctx.arg !=null ? $arg.ast : null)); $ast.updatePositions($name);}
	| token='return' expr? ';' {$ast=new Return($ctx.expr!=null ? $expr.ast : null);$ast.updatePositions($token); }
	;
	
asignacion returns [Assignment ast]
	: left=expr ':=' right=expr ';' {$ast=new Assignment($left.ast,$right.ast);}
	;

run returns [Run ast] locals [List<Expression> arguments=new ArrayList<Expression>();]
	: 'run' name = IDENT  '(' (arg {$arguments=$arg.ast;})? ')' ';' {$ast=new Run($name.text,$arguments);$ast.updatePositions($name);}
	;

arg returns [List<Expression> ast=new ArrayList<Expression>()]
	: e1=expr{$ast.add($e1.ast);} (',' e2=expr {$ast.add($e2.ast);})*
	;

expr returns [Expression ast] locals [List<Expression> arguments=new ArrayList<Expression>();]:
	INT_CONSTANT {$ast=new IntConstant($INT_CONSTANT);}
	| REAL_CONSTANT {$ast=new RealConstant($REAL_CONSTANT);}
	| CHAR_CONSTANT {$ast=new CharConstant($CHAR_CONSTANT);}
	| IDENT { $ast = new Variable($IDENT.text);$ast.updatePositions($IDENT); }
	| name=IDENT '(' (arg {$arguments=$arg.ast;})? ')' {$ast= new FunctionCall($name.text,$arguments);$ast.updatePositions($name);}
	| exprArray=expr '[' index=expr ']' {$ast=new ArrayAccess($exprArray.ast,$index.ast);}
	| expStruct=expr '.' IDENT {$ast=new StructAccess($expStruct.ast,$IDENT.text);}
	| '-' expr {$ast=new Negative($expr.ast);}
	| '(' expr ')' {$ast=$expr.ast;}
	| 'not' expr {$ast=new Negation($expr.ast);}
	| 'to' '<' tipo '>' '(' expr ')' {$ast=new Cast($tipo.ast,$expr.ast);}
	| left=expr operator=('*' | '/' | 'mod') right=expr {$ast=new Arithmetic($left.ast,$operator.text,$right.ast);}
	| left=expr operator=('+' | '-') right=expr {$ast=new Arithmetic($left.ast,$operator.text,$right.ast);}
	| left=expr operator=('<' | '>' | '>=' | '<=') right=expr {$ast=new Relational($left.ast,$operator.text,$right.ast);}
	| left=expr operator=('=' | '<>') right=expr {$ast=new Relational($left.ast,$operator.text,$right.ast);}
	| left=expr operator='and' right=expr {$ast=new Logical($left.ast,$operator.text,$right.ast);}
	| left=expr operator='or' right=expr  {$ast=new Logical($left.ast,$operator.text,$right.ast);}
	;