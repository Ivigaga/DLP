// Generated with VGen 2.0.0

grammar Grammar;

@header {
	    import ast.expression.*;
	    import ast.sentence.*;
	    import ast.type.*;
	    import ast.definition.*;
	    import ast.*;
}

program returns[Program ast]
    : name=IDENT global? methods+=IDENT* features+=feature* run { $ast = new Program($name, ($global.ctx == null) ? null : $global.ast, $methods, $features, $run.ast); }
	;

global returns[Global ast]
    : defTuples+=defTuple* defVariables+=defVariable* { $ast = new Global($defTuples, $defVariables); }      
	;

defTuple returns[DefTuple ast]
    : tuple=IDENT defFields+=defField*    { $ast = new DefTuple($tuple, $defFields); }           
	;

defField returns[DefField ast]
    : field=IDENT type                    { $ast = new DefField($field, $type.ast); }            
	;

type returns[Type ast]
    :                                     { $ast = new IntType(); }                              
    |                                     { $ast = new FloatType(); }                            
    |                                     { $ast = new CharType(); }                             
    | INT_LITERAL type                    { $ast = new ArrayType($INT_LITERAL, $type.ast); }     
    | tupleName=IDENT                     { $ast = new TupleType($tupleName); }                  
    |                                     { $ast = new VoidType(); }                             
    |                                     { $ast = new ErrorType(); }                            
	;

defVariable returns[DefVariable ast]
    : variable=IDENT type                 { $ast = new DefVariable($variable, $type.ast); }      
	;

feature returns[Feature ast]
    : name=IDENT parameters+=defVariable* type locals+=defVariable* sentences+=sentence* { $ast = new Feature($name, $parameters, $type.ast, $locals, $sentences); }
	;

sentence returns[Sentence ast]
    : expressions+=expression*            { $ast = new Print($expressions); }                    
    | expressions+=expression*            { $ast = new Println($expressions); }                  
    | expressions+=expression*            { $ast = new Read($expressions); }                     
    | left=expression right=expression    { $ast = new Assignment($left.ast, $right.ast); }      
    | expression body+=sentence* else_body+=sentence* { $ast = new If($expression.ast, $body, $else_body); } 
    | assignments+=assignment* expression body+=sentence* { $ast = new Until($assignments, $expression.ast, $body); }
    | name=IDENT arguments+=expression*   { $ast = new ProcInvocation($name, $arguments); }      
    | expression?                         { $ast = new Return(($expression.ctx == null) ? null : $expression.ast); }
	;

expression returns[Expression ast]
    : name=IDENT                          { $ast = new IntConstant($name); }                     
    | name=IDENT                          { $ast = new RealConstant($name); }                    
    | name=IDENT                          { $ast = new CharConstant($name); }                    
    | name=IDENT                          { $ast = new Variable($name); }                        
    | name=IDENT arguments+=expression*   { $ast = new FunctionCall($name, $arguments); }        
    | name=expression index=expression    { $ast = new ArrayAccess($name.ast, $index.ast); }     
    | expression field=IDENT              { $ast = new StructAccess($expression.ast, $field); }  
    | expression                          { $ast = new Negative($expression.ast); }              
    | expression                          { $ast = new Negation($expression.ast); }              
    | type expression                     { $ast = new Cast($type.ast, $expression.ast); }       
    | left=expression operator=IDENT right=expression { $ast = new Arithmetic($left.ast, $operator, $right.ast); }
    | left=expression operator=IDENT right=expression { $ast = new Logical($left.ast, $operator, $right.ast); }
    | left=expression operator=IDENT right=expression { $ast = new Relational($left.ast, $operator, $right.ast); }
	;

assignment returns[Assignment ast]
    : left=expression right=expression    { $ast = new Assignment($left.ast, $right.ast); }      
	;

run returns[Run ast]
    : name=IDENT expressions+=expression* { $ast = new Run($name, $expressions); }               
	;


// ---------------------------------------------------------------
// Tokens

IDENT: [a-zA-Z_][a-zA-Z0-9_]*;
INT_LITERAL: [0-9]+;
