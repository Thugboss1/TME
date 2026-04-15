// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions.zenclasses;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import stanhebben.zenscript.compiler.EnvironmentMethod;
import stanhebben.zenscript.util.MethodOutput;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.compiler.EnvironmentClass;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.definitions.ParsedFunction;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import stanhebben.zenscript.expression.ExpressionThis;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.ZenTokener;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.util.Map;
import java.util.List;
import stanhebben.zenscript.compiler.EnvironmentScript;
import stanhebben.zenscript.type.ZenTypeZenClass;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedZenClass
{
    public final ZenPosition position;
    public final String name;
    public final String className;
    public final ZenTypeZenClass type;
    private final EnvironmentScript classEnvironment;
    private final List<ParsedClassConstructor> constructors;
    private final List<ParsedZenClassField> statics;
    private final List<ParsedZenClassField> nonStatics;
    private final List<ParsedZenClassMethod> methods;
    private final Map<String, ZenNativeMember> members;
    public Class thisClass;
    
    public ParsedZenClass(final ZenPosition position, final String name, final String className, final EnvironmentScript classEnvironment) {
        this.constructors = new LinkedList<ParsedClassConstructor>();
        this.statics = new LinkedList<ParsedZenClassField>();
        this.nonStatics = new LinkedList<ParsedZenClassField>();
        this.methods = new LinkedList<ParsedZenClassMethod>();
        this.members = new LinkedHashMap<String, ZenNativeMember>();
        this.position = position;
        this.name = name;
        this.className = className;
        this.classEnvironment = classEnvironment;
        this.type = new ZenTypeZenClass(this);
    }
    
    public static ParsedZenClass parse(final ZenTokener parser, final IEnvironmentGlobal environmentGlobal) {
        final EnvironmentScript classEnvironment = new EnvironmentScript(environmentGlobal);
        parser.next();
        final Token id = parser.required(1, "ClassName required");
        parser.required(5, "{ expected");
        final String name = id.getValue();
        final ZenPosition position = id.getPosition();
        final ParsedZenClass classTemplate = new ParsedZenClass(position, name, environmentGlobal.makeClassNameWithMiddleName(position.getFile().getClassName() + "_" + name + "_"), classEnvironment);
        classEnvironment.putValue(name, new SymbolType(classTemplate.type), classTemplate.position);
        Token keyword;
        while ((keyword = parser.optional(127, 126, 667, 987654321, 108)) != null) {
            final int type = keyword.getType();
            switch (type) {
                case 126:
                case 127:
                case 667: {
                    classTemplate.addField(ParsedZenClassField.parse(parser, classEnvironment, type == 667, classTemplate.className));
                    continue;
                }
                case 987654321: {
                    classTemplate.addConstructor(ParsedClassConstructor.parse(parser, classEnvironment));
                    continue;
                }
                case 108: {
                    classTemplate.addMethod(ParsedZenClassMethod.parse(parser, classEnvironment, classTemplate.className));
                    continue;
                }
            }
        }
        parser.required(6, "} expected");
        return classTemplate;
    }
    
    private void addMethod(final ParsedZenClassMethod parsedMethod) {
        final ParsedFunction method = parsedMethod.method;
        this.methods.add(parsedMethod);
        if (!this.members.containsKey(method.getName())) {
            this.members.put(method.getName(), new ZenNativeMember());
            this.classEnvironment.putValue(method.getName(), position1 -> new ExpressionThis(position1, this.type).getMember(position1, this.classEnvironment, method.getName()), this.position);
        }
        parsedMethod.addToMember(this.members.get(method.getName()));
        for (int i = 0; i < method.getArguments().size(); ++i) {
            final ParsedFunctionArgument argument = method.getArguments().get(i);
            if (argument.getDefaultExpression() != null) {
                this.addField(new ParsedZenClassField(true, argument.getType(), argument.getDefaultExpression(), method.getDefaultParameterFieldName(i), this.className));
            }
        }
    }
    
    private void addConstructor(final ParsedClassConstructor parsedClassConstructor) {
        this.constructors.add(parsedClassConstructor);
    }
    
    private void addField(final ParsedZenClassField parsedZenClassField) {
        final String fieldName = parsedZenClassField.name;
        if (!this.members.containsKey(fieldName)) {
            this.members.put(fieldName, new ZenNativeMember());
        }
        parsedZenClassField.addMethodsToMember(this.members.get(fieldName));
        if (parsedZenClassField.isStatic) {
            this.statics.add(parsedZenClassField);
            this.classEnvironment.putValue(fieldName, position1 -> this.type.getStaticMember(position1, this.classEnvironment, fieldName), this.position);
        }
        else {
            this.nonStatics.add(parsedZenClassField);
            this.classEnvironment.putValue(fieldName, position1 -> new ExpressionThis(position1, this.type).getMember(position1, this.classEnvironment, fieldName), this.position);
        }
    }
    
    public void writeClass(final IEnvironmentGlobal environmentGlobal) {
        final ClassWriter newClass = new ZenClassWriter(2);
        newClass.visitSource(this.position.getFileName(), (String)null);
        newClass.visit(50, 1, this.className, (String)null, "java/lang/Object", new String[0]);
        final EnvironmentClass environmentNewClass = new EnvironmentClass((ClassVisitor)newClass, this.classEnvironment);
        environmentNewClass.putValue("this", position1 -> new ExpressionThis(position1, this.type), this.position);
        this.writeStatics(newClass, environmentNewClass);
        this.visitNonStatics(newClass);
        this.writeConstructors(newClass, environmentNewClass);
        this.writeMethods(newClass, environmentNewClass);
        newClass.visitEnd();
        final byte[] thisClassArray = newClass.toByteArray();
        environmentGlobal.putClass(this.className, thisClassArray);
        this.thisClass = new ClassLoader() {
            private Class<?> find(final byte[] array) {
                return this.defineClass(ParsedZenClass.this.className, array, 0, array.length);
            }
        }.find(thisClassArray);
    }
    
    private void visitNonStatics(final ClassWriter newClass) {
        for (final ParsedZenClassField nonStatic : this.nonStatics) {
            nonStatic.visit(newClass);
        }
    }
    
    private void writeStatics(final ClassWriter newClass, final EnvironmentClass environmentNewClass) {
        if (!this.statics.isEmpty()) {
            final MethodOutput clinit = new MethodOutput((ClassVisitor)newClass, 9, "<clinit>", "()V", null, null);
            final EnvironmentMethod clinitEnvironment = new EnvironmentMethod(clinit, environmentNewClass);
            clinit.start();
            for (final ParsedZenClassField aStatic : this.statics) {
                aStatic.writeAll(clinitEnvironment, newClass, clinit, this.className);
            }
            clinit.ret();
            clinit.end();
        }
    }
    
    private void writeConstructors(final ClassWriter newClass, final EnvironmentClass environmentNewClass) {
        for (final ParsedClassConstructor constructor : this.constructors) {
            constructor.writeAll(environmentNewClass, (ClassVisitor)newClass, this.nonStatics, this.className, this.position);
        }
    }
    
    private void writeMethods(final ClassWriter newClass, final EnvironmentClass environmentNewClass) {
        for (final ParsedZenClassMethod parsedMethod : this.methods) {
            parsedMethod.writeAll((ClassVisitor)newClass, environmentNewClass);
        }
    }
    
    public ZenType[] predictCallTypes(final int numArguments) {
        for (final ParsedClassConstructor con : this.constructors) {
            if (con.types.length == numArguments) {
                return con.types;
            }
        }
        return new ZenType[0];
    }
    
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression[] arguments) {
        for (final ParsedClassConstructor constructor : this.constructors) {
            if (constructor.canAccept(arguments, environment)) {
                return constructor.call(position, arguments, this.type);
            }
        }
        environment.error("Could not find constructor for " + this.name + "with " + arguments.length + " arguments.");
        return new ExpressionInvalid(position);
    }
    
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name, final boolean isStatic) {
        if (this.members.containsKey(name)) {
            return isStatic ? this.members.get(name).instance(position, environment) : this.members.get(name).instance(position, environment, value);
        }
        environment.error("Could not find " + (isStatic ? "static " : "") + "member " + name);
        return new ExpressionInvalid(position);
    }
}
