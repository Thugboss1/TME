// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

public class JsonFormatter
{
    private static final String INDENT = "   ";
    private static final String NEW_LINE;
    private static final int MODE_SINGLE = 100;
    private static final int MODE_DOUBLE = 101;
    private static final int MODE_ESCAPE_SINGLE = 102;
    private static final int MODE_ESCAPE_DOUBLE = 103;
    private static final int MODE_BETWEEN = 104;
    
    private static void appendIndent(final StringBuilder sb, int count) {
        while (count > 0) {
            sb.append("   ");
            --count;
        }
    }
    
    public static String prettyPrint(String input) {
        input = input.replaceAll("[\\r\\n]", "");
        final StringBuilder output = new StringBuilder(input.length() * 2);
        int mode = 104;
        int depth = 0;
        for (int i = 0; i < input.length(); ++i) {
            final char ch = input.charAt(i);
            switch (mode) {
                case 104: {
                    switch (ch) {
                        case '[':
                        case '{': {
                            output.append(ch);
                            output.append(JsonFormatter.NEW_LINE);
                            appendIndent(output, ++depth);
                            continue;
                        }
                        case ']':
                        case '}': {
                            output.append(JsonFormatter.NEW_LINE);
                            appendIndent(output, --depth);
                            output.append(ch);
                            continue;
                        }
                        case ',': {
                            output.append(ch);
                            output.append(JsonFormatter.NEW_LINE);
                            appendIndent(output, depth);
                            continue;
                        }
                        case ':': {
                            output.append(" : ");
                            continue;
                        }
                        case '\'': {
                            output.append(ch);
                            mode = 100;
                            continue;
                        }
                        case '\"': {
                            output.append(ch);
                            mode = 101;
                            continue;
                        }
                        case ' ': {
                            continue;
                        }
                        default: {
                            output.append(ch);
                            continue;
                        }
                    }
                    break;
                }
                case 102: {
                    output.append(ch);
                    mode = 100;
                    break;
                }
                case 103: {
                    output.append(ch);
                    mode = 101;
                    break;
                }
                case 100: {
                    output.append(ch);
                    switch (ch) {
                        case '\'': {
                            mode = 104;
                            break;
                        }
                        case '\\': {
                            mode = 102;
                            break;
                        }
                    }
                    break;
                }
                case 101: {
                    output.append(ch);
                    switch (ch) {
                        case '\"': {
                            mode = 104;
                            continue;
                        }
                        case '\\': {
                            mode = 103;
                            continue;
                        }
                    }
                    break;
                }
            }
        }
        return output.toString();
    }
    
    static {
        NEW_LINE = System.getProperty("line.separator");
    }
}
