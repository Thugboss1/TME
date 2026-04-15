// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import java.util.List;
import org.objectweb.asm.Label;
import java.util.Collection;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeArrayBasic;
import stanhebben.zenscript.type.ZenTypeArrayList;

public class CastingRuleListArray implements ICastingRule
{
    private final ICastingRule base;
    private final ZenTypeArrayList from;
    private final ZenTypeArrayBasic to;
    
    public CastingRuleListArray(final ICastingRule base, final ZenTypeArrayList from, final ZenTypeArrayBasic to) {
        this.base = base;
        this.from = from;
        this.to = to;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        if (this.base == null) {
            this.compileNoConversion(method.getOutput());
        }
        else {
            this.compileWithConversion(method);
        }
    }
    
    private void compileWithConversion(final IEnvironmentMethod method) {
        final MethodOutput methodOutput = method.getOutput();
        methodOutput.iConst0();
        final int localCounter = methodOutput.local(Integer.TYPE);
        methodOutput.storeInt(localCounter);
        final int localArray = methodOutput.local(this.to.toASMType());
        methodOutput.dup();
        methodOutput.invokeInterface(Collection.class, "size", Integer.TYPE, new Class[0]);
        methodOutput.newArray(this.to.getBaseType().toASMType());
        methodOutput.storeObject(localArray);
        final Label start = new Label();
        final Label end = new Label();
        methodOutput.label(start);
        methodOutput.dup();
        methodOutput.dup();
        methodOutput.invokeInterface(Collection.class, "size", Integer.TYPE, new Class[0]);
        methodOutput.loadInt(localCounter);
        methodOutput.ifICmpLE(end);
        methodOutput.loadInt(localCounter);
        methodOutput.invokeInterface(List.class, "get", Object.class, Integer.TYPE);
        methodOutput.checkCast(this.from.getBaseType().toASMType().getInternalName());
        this.base.compile(method);
        methodOutput.loadObject(localArray);
        methodOutput.swap();
        methodOutput.loadInt(localCounter);
        methodOutput.swap();
        methodOutput.arrayStore(this.to.getBaseType().toASMType());
        methodOutput.iinc(localCounter);
        methodOutput.goTo(start);
        methodOutput.label(end);
        methodOutput.pop();
        methodOutput.pop();
        methodOutput.loadObject(localArray);
    }
    
    private void compileNoConversion(final MethodOutput methodOutput) {
        methodOutput.iConst0();
        methodOutput.newArray(this.to.getBaseType().toASMType());
        methodOutput.invokeInterface(Collection.class, "toArray", Object[].class, Object[].class);
        methodOutput.checkCast(this.to.toJavaClass());
    }
    
    @Override
    public ZenType getInputType() {
        return this.from;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.to;
    }
}
