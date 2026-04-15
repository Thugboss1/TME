// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.iterator;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Label;
import org.objectweb.asm.Type;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.IZenIterator;

public class IteratorMap implements IZenIterator
{
    private final MethodOutput methodOutput;
    private final ZenTypeAssociative type;
    private int iterator;
    
    public IteratorMap(final MethodOutput methodOutput, final ZenTypeAssociative type) {
        this.methodOutput = methodOutput;
        this.type = type;
    }
    
    @Override
    public void compileStart(final int[] locals) {
        this.methodOutput.invokeInterface(Map.class, "entrySet", Set.class, new Class[0]);
        this.iterator = this.methodOutput.local(Type.getType((Class)Iterator.class));
        this.methodOutput.invokeInterface(Set.class, "iterator", Iterator.class, new Class[0]);
        this.methodOutput.storeObject(this.iterator);
    }
    
    @Override
    public void compilePreIterate(final int[] locals, final Label exit) {
        this.methodOutput.loadObject(this.iterator);
        this.methodOutput.invokeInterface(Iterator.class, "hasNext", Boolean.TYPE, new Class[0]);
        this.methodOutput.ifEQ(exit);
        this.methodOutput.loadObject(this.iterator);
        this.methodOutput.invokeInterface(Iterator.class, "next", Object.class, new Class[0]);
        this.methodOutput.dup();
        this.methodOutput.invokeInterface(Map.Entry.class, "getKey", Object.class, new Class[0]);
        this.methodOutput.checkCast(ZenTypeUtil.internal(this.type.getKeyType().toJavaClass()));
        this.methodOutput.store(this.type.getKeyType().toASMType(), locals[0]);
        this.methodOutput.invokeInterface(Map.Entry.class, "getValue", Object.class, new Class[0]);
        this.methodOutput.checkCast(ZenTypeUtil.internal(this.type.getValueType().toJavaClass()));
        this.methodOutput.store(this.type.getValueType().toASMType(), locals[1]);
    }
    
    @Override
    public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
        this.methodOutput.goTo(repeat);
    }
    
    @Override
    public void compileEnd() {
    }
    
    @Override
    public ZenType getType(final int i) {
        return (i == 1) ? this.type.getValueType() : this.type.getKeyType();
    }
}
