// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

enum TokenType
{
    START, 
    END, 
    COMMA, 
    EQUALS, 
    COLON, 
    OPEN_CURLY, 
    CLOSE_CURLY, 
    OPEN_SQUARE, 
    CLOSE_SQUARE, 
    VALUE, 
    NEWLINE, 
    UNQUOTED_TEXT, 
    SUBSTITUTION, 
    PROBLEM, 
    COMMENT, 
    PLUS_EQUALS;
}
