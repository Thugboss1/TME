// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import java.util.Iterator;
import com.zeitheron.hammercore.utils.math.functions.FunctionMath;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.math.functions.ExpressionFunction;
import java.util.List;

public class ExpressionEvaluator
{
    private final String str;
    private int pos;
    private int ch;
    private final List<ExpressionFunction> functions;
    
    public ExpressionEvaluator(String str) {
        this.pos = -1;
        this.functions = new ArrayList<ExpressionFunction>();
        this.addFunction(FunctionMath.inst);
        str = str.replaceAll("\u1d28", "PI");
        str = str.replaceAll("PI", "3.141592653589793");
        str = str.replaceAll("E", "2.718281828459045");
        this.str = str;
    }
    
    private void nextChar() {
        this.ch = ((++this.pos < this.str.length()) ? this.str.charAt(this.pos) : -1);
    }
    
    private boolean eat(final int charToEat) {
        while (this.ch == 32) {
            this.nextChar();
        }
        if (this.ch == charToEat) {
            this.nextChar();
            return true;
        }
        return false;
    }
    
    public final double parse() {
        this.pos = -1;
        this.nextChar();
        final double x = this.parseExpression();
        if (this.pos < this.str.length()) {
            throw new RuntimeException("Unexpected: " + (char)this.ch);
        }
        return x;
    }
    
    private double parseExpression() {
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
    
    private double parseTerm() {
        double x = this.parseFactor();
        while (true) {
            if (this.eat(42)) {
                x *= this.parseFactor();
            }
            else if (this.eat(47) || this.eat(58)) {
                x /= this.parseFactor();
            }
            else if (this.eat(37)) {
                x %= this.parseFactor();
            }
            else {
                if (!this.eat(94)) {
                    break;
                }
                x = Math.pow(x, this.parseFactor());
            }
        }
        return x;
    }
    
    private double parseFactor() {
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
            x = Double.parseDouble(this.str.substring(startPos, this.pos));
        }
        else {
            if (this.ch < 97 || this.ch > 122) {
                throw new RuntimeException("Unexpected: " + (char)this.ch);
            }
            while (this.ch >= 97 && this.ch <= 122) {
                this.nextChar();
            }
            final String func = this.str.substring(startPos, this.pos).toLowerCase();
            x = this.parseFactor();
            boolean funcFound = false;
            for (final ExpressionFunction f : this.functions) {
                if (f.accepts(func, x)) {
                    x = f.apply(func, x);
                    funcFound = true;
                    break;
                }
            }
            if (!funcFound) {
                throw new RuntimeException("Unknown function: " + func);
            }
        }
        return x;
    }
    
    public void addFunction(final ExpressionFunction func) {
        if (this.functions.contains(func)) {
            return;
        }
        this.functions.add(func);
    }
    
    public static String evaluate(final String expression, final ExpressionFunction... functions) {
        final double result = evaluateDouble(expression, functions);
        if (result == Math.floor(result)) {
            return (int)result + "";
        }
        return result + "";
    }
    
    public static double evaluateDouble(final String expression, final ExpressionFunction... functions) {
        try {
            return Double.parseDouble(expression);
        }
        catch (final Throwable t) {
            final ExpressionEvaluator eval = new ExpressionEvaluator(expression);
            for (final ExpressionFunction func : functions) {
                eval.addFunction(func);
            }
            return eval.parse();
        }
    }
}
