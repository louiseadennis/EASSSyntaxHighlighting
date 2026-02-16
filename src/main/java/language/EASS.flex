package language;

import language.psi.EASStypes;
import com.intellij.lexer.FlexLexer;
import grammar.EASSElementType;
import language.psi.GwendolenTypes;
import com.intellij.psi.TokenType;

%%

%class EASSLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{
%eof}

EASS="EASS"

ABSTRACTION="abstraction:"