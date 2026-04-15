// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions.zenclasses;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import org.objectweb.asm.ClassWriter;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.EnvironmentScript;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class ParsedZenClassField
{
    public final boolean isStatic;
    public final ParsedExpression initializer;
    public final String name;
    private final String ownerName;
    public ZenType type;
    
    public ParsedZenClassField(final boolean isStatic, final ZenType type, final ParsedExpression initializer, final String name, final String ownerName) {
        this.isStatic = isStatic;
        this.type = type;
        this.initializer = initializer;
        this.name = name;
        this.ownerName = ownerName;
    }
    
    public static ParsedZenClassField parse(final ZenTokener parser, final EnvironmentScript classEnvironment, final boolean isStatic, final String ownerName) {
        final String name = parser.required(1, "Identifier expected").getValue();
        ZenType type = ZenType.ANY;
        if (parser.optional(120) != null) {
            type = ZenType.read(parser, classEnvironment);
        }
        ParsedExpression initializer = null;
        if (parser.optional(39) != null) {
            initializer = ParsedExpression.read(parser, classEnvironment);
        }
        parser.required(33, "; expected");
        return new ParsedZenClassField(isStatic, type, initializer, name, ownerName);
    }
    
    void addMethodsToMember(final ZenNativeMember zenNativeMember) {
        zenNativeMember.setGetter(new ZenClassFieldMethod(false));
        zenNativeMember.setSetter(new ZenClassFieldMethod(true));
    }
    
    public boolean hasInitializer() {
        return this.initializer != null;
    }
    
    public void visit(final ClassWriter newClass) {
        newClass.visitField(this.isStatic ? 9 : 1, this.name, this.type.toASMType().getDescriptor(), (String)null, (Object)null).visitEnd();
    }
    
    public void writeAll(final IEnvironmentMethod clinitEnvironment, final ClassWriter newClass, final MethodOutput clinit, final String className) {
        final Expression expression = this.hasInitializer() ? this.initializer.compile(clinitEnvironment, this.type).eval(clinitEnvironment) : null;
        if (this.type == ZenType.ANY && expression != null) {
            this.type = expression.getType();
        }
        this.visit(newClass);
        if (expression != null) {
            expression.compile(true, clinitEnvironment);
            clinit.putStaticField(className, this.name, this.type.toASMType().getDescriptor());
        }
    }
    
    private final class ZenClassFieldMethod implements IJavaMethod
    {
        private final boolean isSetter;
        
        private ZenClassFieldMethod(final boolean isSetter) {
            this.isSetter = isSetter;
        }
        
        @Override
        public boolean isStatic() {
            return ParsedZenClassField.this.isStatic;
        }
        
        @Override
        public boolean accepts(final int numArguments) {
            return numArguments == (this.isSetter ? 1 : 0);
        }
        
        @Override
        public boolean accepts(final IEnvironmentGlobal environment, final Expression... arguments) {
            return this.accepts(arguments.length) && (!this.isSetter || arguments[0].getType().canCastImplicit(ParsedZenClassField.this.type, environment));
        }
        
        @Override
        public int getPriority(final IEnvironmentGlobal environment, final Expression... arguments) {
            return this.accepts(environment, arguments) ? 1 : -1;
        }
        
        @Override
        public void invokeVirtual(final MethodOutput output) {
            if (this.isStatic()) {
                if (this.isSetter) {
                    output.putStaticField(ParsedZenClassField.this.ownerName, ParsedZenClassField.this.name, ParsedZenClassField.this.type.getSignature());
                }
                else {
                    output.getStaticField(ParsedZenClassField.this.ownerName, ParsedZenClassField.this.name, ParsedZenClassField.this.type.getSignature());
                }
            }
            else if (this.isSetter) {
                output.putField(ParsedZenClassField.this.ownerName, ParsedZenClassField.this.name, ParsedZenClassField.this.type.getSignature());
            }
            else {
                output.getField(ParsedZenClassField.this.ownerName, ParsedZenClassField.this.name, ParsedZenClassField.this.type.getSignature());
            }
        }
        
        @Override
        public void invokeStatic(final MethodOutput output) {
            if (!this.isStatic()) {
                throw new IllegalArgumentException("Cannot invoke nonstatic method from a static context");
            }
            output.getStaticField(ParsedZenClassField.this.ownerName, ParsedZenClassField.this.name, ParsedZenClassField.this.type.getSignature());
        }
        
        @Override
        public ZenType[] getParameterTypes() {
            return this.isSetter ? new ZenType[] { ParsedZenClassField.this.type } : new ZenType[0];
        }
        
        @Override
        public ZenType getReturnType() {
            return this.isSetter ? ZenType.VOID : ParsedZenClassField.this.type;
        }
        
        @Override
        public boolean isVarargs() {
            return false;
        }
        
        @Override
        public String getErrorDescription() {
            return "INTERNAL METHOD";
        }
    }
}
