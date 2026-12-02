grammar CMinus;

// PARSER: C- de Louden con las ampliaciones acordadas.
program
    : declaration+ EOF
    ;
declaration
    : varDeclaration
    | funDeclaration
    ;
varDeclaration
    : typeSpecifier ID ';'
    | typeSpecifier ID '[' NUM ']' ';'
    ;
typeSpecifier
    : INT | VOID | CHAR | BOOL
    ;
funDeclaration
    : typeSpecifier ID '(' params ')' compoundStmt
    ;
params
    : VOID
    | paramList
    ;
paramList
    : param (',' param)*
    ;
param
    : typeSpecifier ID
    | typeSpecifier ID '[' ']'
    ;
compoundStmt
    : '{' localDeclarations* statement* '}'
    ;
localDeclarations
    : varDeclaration
    ;
statement
    : expressionStmt
    | compoundStmt
    | selectionStmt
    | iterationStmt
    | forStmt
    | returnStmt
    ;
expressionStmt
    : expression? ';'
    ;
// El else se asocia al if mas cercano sin else.
selectionStmt
    : IF '(' expression ')' statement (ELSE statement)?
    ;
iterationStmt
    : WHILE '(' expression ')' statement
    ;
// Expresiones opcionales; no se admiten declaraciones en la cabecera.
forStmt
    : FOR '(' inicializacion=expression? ';'
              condicion=expression? ';'
              actualizacion=expression? ')' statement
    ;
returnStmt
    : RETURN expression? ';'
    ;
// Asignacion asociativa por la derecha.
expression
    : var '=' expression
    | logicalOrExpression
    ;
logicalOrExpression
    : logicalAndExpression ('||' logicalAndExpression)*
    ;
logicalAndExpression
    : simpleExpression ('&&' simpleExpression)*
    ;
var
    : ID
    | ID '[' expression ']'
    ;
// Como en Louden, no se permiten comparaciones encadenadas.
simpleExpression
    : additiveExpression (relop additiveExpression)?
    ;
relop
    : '<=' | '<' | '>' | '>=' | '==' | '!='
    ;
additiveExpression
    : term (('+' | '-') term)*
    ;
term
    : unaryExpression (('*' | '/' | '%') unaryExpression)*
    ;
unaryExpression
    : op=('-' | '!') unaryExpression
    | factor
    ;
factor
    : '(' expression ')'
    | var
    | call
    | NUM
    | CHAR_LITERAL
    | TRUE
    | FALSE
    ;
call
    : ID '(' args ')'
    ;
args
    : argList?
    ;
argList
    : expression (',' expression)*
    ;

// LEXER: palabras reservadas antes de los identificadores.
IF      : 'if';
ELSE    : 'else';
INT     : 'int';
RETURN  : 'return';
VOID    : 'void';
WHILE   : 'while';
FOR     : 'for';
CHAR    : 'char';
BOOL    : 'bool';
TRUE    : 'true';
FALSE   : 'false';

// Louden solo permite letras en los identificadores.
ID : [a-zA-Z]+;
NUM : [0-9]+;

CHAR_LITERAL
    : '\'' (ESCAPE_CHAR | ~['\\\r\n]) '\''
    ;
fragment ESCAPE_CHAR
    : '\\' [nrt0'\\]
    ;
COMMENT
    : '/*' .*? '*/' -> skip
    ;
WS
    : [ \t\r\n]+ -> skip
    ;