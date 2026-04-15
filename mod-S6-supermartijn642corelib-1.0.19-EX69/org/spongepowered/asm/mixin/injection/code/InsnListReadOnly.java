// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.injection.code;

import java.util.Iterator;
import java.util.ListIterator;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;

class InsnListReadOnly extends InsnList
{
    private InsnList insnList;
    
    public InsnListReadOnly(final InsnList insns) {
        this.insnList = insns;
    }
    
    void dispose() {
        this.insnList = null;
    }
    
    public final void set(final AbstractInsnNode location, final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public final void add(final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public final void add(final InsnList insns) {
        throw new UnsupportedOperationException();
    }
    
    public final void insert(final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public final void insert(final InsnList insns) {
        throw new UnsupportedOperationException();
    }
    
    public final void insert(final AbstractInsnNode location, final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public final void insert(final AbstractInsnNode location, final InsnList insns) {
        throw new UnsupportedOperationException();
    }
    
    public final void insertBefore(final AbstractInsnNode location, final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public final void insertBefore(final AbstractInsnNode location, final InsnList insns) {
        throw new UnsupportedOperationException();
    }
    
    public final void remove(final AbstractInsnNode insn) {
        throw new UnsupportedOperationException();
    }
    
    public AbstractInsnNode[] toArray() {
        return this.insnList.toArray();
    }
    
    public int size() {
        return this.insnList.size();
    }
    
    public AbstractInsnNode getFirst() {
        return this.insnList.getFirst();
    }
    
    public AbstractInsnNode getLast() {
        return this.insnList.getLast();
    }
    
    public AbstractInsnNode get(final int index) {
        return this.insnList.get(index);
    }
    
    public boolean contains(final AbstractInsnNode insn) {
        return this.insnList.contains(insn);
    }
    
    public int indexOf(final AbstractInsnNode insn) {
        return this.insnList.indexOf(insn);
    }
    
    public ListIterator<AbstractInsnNode> iterator() {
        return this.insnList.iterator();
    }
    
    public ListIterator<AbstractInsnNode> iterator(final int index) {
        return this.insnList.iterator(index);
    }
    
    public final void resetLabels() {
        this.insnList.resetLabels();
    }
}
