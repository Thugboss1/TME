// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.iterator;

import org.objectweb.asm.Label;
import org.objectweb.asm.Type;
import java.util.Iterator;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.IZenIterator;

public class IteratorList implements IZenIterator
{
    private final MethodOutput methodOutput;
    private final ZenType iteratorType;
    private int iterator;
    
    public IteratorList(final MethodOutput methodOutput, final ZenType iteratorType) {
        this.methodOutput = methodOutput;
        this.iteratorType = iteratorType;
    }
    
    @Override
    public void compileStart(final int[] locals) {
        this.iterator = this.methodOutput.local(Type.getType((Class)Iterator.class));
        this.methodOutput.invokeInterface(Iterable.class, "iterator", Iterator.class, new Class[0]);
        this.methodOutput.storeObject(this.iterator);
        this.methodOutput.iConst0();
        this.methodOutput.storeInt(locals[0]);
    }
    
    @Override
    public void compilePreIterate(final int[] locals, final Label exit) {
        this.methodOutput.loadObject(this.iterator);
        this.methodOutput.invokeInterface(Iterator.class, "hasNext", Boolean.TYPE, new Class[0]);
        this.methodOutput.ifEQ(exit);
        this.methodOutput.loadObject(this.iterator);
        this.methodOutput.invokeInterface(Iterator.class, "next", Object.class, new Class[0]);
        this.methodOutput.checkCast(this.iteratorType.toASMType().getInternalName());
        this.methodOutput.store(this.iteratorType.toASMType(), locals[1]);
    }
    
    @Override
    public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
        this.methodOutput.iinc(locals[0]);
        this.methodOutput.goTo(repeat);
    }
    
    @Override
    public void compileEnd() {
    }
    
    @Override
    public ZenType getType(final int i) {
        return (i == 0) ? ZenType.INT : this.iteratorType;
    }
}
