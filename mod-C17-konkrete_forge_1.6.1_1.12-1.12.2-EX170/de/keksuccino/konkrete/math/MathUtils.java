// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.math;

import java.util.Random;

public class MathUtils
{
    public static boolean isIntegerOrDouble(final String value) {
        try {
            if (value.contains(".")) {
                Double.parseDouble(value);
            }
            else {
                Integer.parseInt(value);
            }
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean isInteger(final String value) {
        try {
            Integer.parseInt(value);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean isDouble(final String value) {
        try {
            Double.parseDouble(value);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean isLong(final String value) {
        try {
            Long.parseLong(value);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean isFloat(final String value) {
        try {
            Float.parseFloat(value);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static int getRandomNumberInRange(final int min, final int max) {
        if (min >= max) {
            return min;
        }
        final Random r = new Random();
        return r.nextInt(max - min + 1) + min;
    }
    
    public static double calculateFromString(final String in) {
        if (isDouble(in)) {
            return Double.parseDouble(in);
        }
        try {
            return new Object() {
                int pos = -1;
                int ch;
                
                void nextChar() {
                    this.ch = ((++this.pos < in.length()) ? in.charAt(this.pos) : -1);
                }
                
                boolean eat(final int charToEat) {
                    while (this.ch == 32) {
                        this.nextChar();
                    }
                    if (this.ch == charToEat) {
                        this.nextChar();
                        return true;
                    }
                    return false;
                }
                
                double parse() {
                    this.nextChar();
                    final double x = this.parseExpression();
                    if (this.pos < in.length()) {
                        throw new RuntimeException("[KONKRETE] Unexpected: " + (char)this.ch);
                    }
                    return x;
                }
                
                double parseExpression() {
                    double x = this.parseTerm();
                    while (true) {
                        if (this.eat(43)) {
                            x += this.parseTerm();
                        }
                        else {
                            if (!this.eat(45)) {
                                break;
                            }
                            x -= this.parseTerm();
                        }
                    }
                    return x;
                }
                
                double parseTerm() {
                    double x = this.parseFactor();
                    while (true) {
                        if (this.eat(42)) {
                            x *= this.parseFactor();
                        }
                        else {
                            if (!this.eat(47)) {
                                break;
                            }
                            x /= this.parseFactor();
                        }
                    }
                    return x;
                }
                
                double parseFactor() {
                    if (this.eat(43)) {
                        return this.parseFactor();
                    }
                    if (this.eat(45)) {
                        return -this.parseFactor();
                    }
                    final int startPos = this.pos;
                    double x;
                    if (this.eat(40)) {
                        x = this.parseExpression();
                        this.eat(41);
                    }
                    else if ((this.ch >= 48 && this.ch <= 57) || this.ch == 46) {
                        while ((this.ch >= 48 && this.ch <= 57) || this.ch == 46) {
                            this.nextChar();
                        }
                        x = Double.parseDouble(in.substring(startPos, this.pos));
                    }
                    else {
                        if (this.ch < 97 || this.ch > 122) {
                            throw new RuntimeException("[KONKRETE] Unexpected: " + (char)this.ch);
                        }
                        while (this.ch >= 97 && this.ch <= 122) {
                            this.nextChar();
                        }
                        final String func = in.substring(startPos, this.pos);
                        x = this.parseFactor();
                        if (func.equals("sqrt")) {
                            x = Math.sqrt(x);
                        }
                        else if (func.equals("sin")) {
                            x = Math.sin(Math.toRadians(x));
                        }
                        else if (func.equals("cos")) {
                            x = Math.cos(Math.toRadians(x));
                        }
                        else {
                            if (!func.equals("tan")) {
                                throw new RuntimeException("[KONKRETE] Unknown function: " + func);
                            }
                            x = Math.tan(Math.toRadians(x));
                        }
                    }
                    if (this.eat(94)) {
                        x = Math.pow(x, this.parseFactor());
                    }
                    return x;
                }
            }.parse();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }
    
    public static boolean isCalculateableString(final String in) {
        if (isDouble(in)) {
            return true;
        }
        try {
            calculateFromString(in);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
}
