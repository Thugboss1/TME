// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.util.HashMap;
import java.lang.reflect.Field;
import org.objectweb.asm.Type;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Label;
import java.util.Map;
import org.objectweb.asm.commons.LocalVariablesSorter;

public class MethodOutput
{
    private final LocalVariablesSorter visitor;
    private boolean debug;
    private int labelIndex;
    private Map<Label, String> labelNames;
    
    public MethodOutput(final ClassVisitor cls, final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this.debug = false;
        this.labelIndex = 1;
        final MethodVisitor methodVisitor = cls.visitMethod(access, name, descriptor, signature, exceptions);
        this.visitor = new LocalVariablesSorter(access, descriptor, methodVisitor);
    }
    
    public MethodOutput(final ClassVisitor cls, final int access, final String name, final String descriptor, final String signature, final String[] exceptions, final String[] annotations) {
        this.debug = false;
        this.labelIndex = 1;
        final MethodVisitor methodVisitor = cls.visitMethod(access, name, descriptor, signature, exceptions);
        for (final String annotation : annotations) {
            methodVisitor.visitAnnotation(annotation, true);
        }
        this.visitor = new LocalVariablesSorter(access, descriptor, methodVisitor);
    }
    
    public MethodOutput(final LocalVariablesSorter visitor) {
        this.debug = false;
        this.labelIndex = 1;
        this.visitor = visitor;
    }
    
    public void enableDebug() {
        this.debug = true;
    }
    
    public LocalVariablesSorter getVisitor() {
        return this.visitor;
    }
    
    public void start() {
        if (this.debug) {
            System.out.println("--start--");
        }
        this.visitor.visitCode();
    }
    
    public void end() {
        if (this.debug) {
            System.out.println("--end--");
        }
        this.visitor.visitMaxs(0, 0);
        this.visitor.visitEnd();
    }
    
    public void label(final Label label) {
        if (this.debug) {
            System.out.println("Label " + this.getLabelName(label));
        }
        this.visitor.visitLabel(label);
    }
    
    public int local(final Type type) {
        return this.visitor.newLocal(type);
    }
    
    public int local(final Class cls) {
        return this.visitor.newLocal(Type.getType(cls));
    }
    
    public void iConst0() {
        if (this.debug) {
            System.out.println("iconst0");
        }
        this.visitor.visitInsn(3);
    }
    
    public void iConst1() {
        if (this.debug) {
            System.out.println("iconst1");
        }
        this.visitor.visitInsn(4);
    }
    
    public void biPush(final byte value) {
        if (this.debug) {
            System.out.println("bipush");
        }
        this.visitor.visitIntInsn(16, (int)value);
    }
    
    public void siPush(final short value) {
        if (this.debug) {
            System.out.println("sipush");
        }
        this.visitor.visitIntInsn(17, (int)value);
    }
    
    public void aConstNull() {
        if (this.debug) {
            System.out.println("null");
        }
        this.visitor.visitInsn(1);
    }
    
    public void constant(final Object value) {
        if (this.debug) {
            System.out.println("ldc " + value);
        }
        this.visitor.visitLdcInsn(value);
    }
    
    public void pop() {
        if (this.debug) {
            System.out.println("pop");
        }
        this.visitor.visitInsn(87);
    }
    
    public void pop(final boolean large) {
        if (this.debug) {
            System.out.println("pop");
        }
        this.visitor.visitInsn(large ? 88 : 87);
    }
    
    public void dup() {
        if (this.debug) {
            System.out.println("dup");
        }
        this.visitor.visitInsn(89);
    }
    
    public void dup(final boolean large) {
        if (this.debug) {
            System.out.println("dup");
        }
        this.visitor.visitInsn(large ? 92 : 89);
    }
    
    public void dup2() {
        if (this.debug) {
            System.out.println("dup2");
        }
        this.visitor.visitInsn(92);
    }
    
    public void dupX1() {
        if (this.debug) {
            System.out.println("dupx1");
        }
        this.visitor.visitInsn(90);
    }
    
    public void dupX2() {
        if (this.debug) {
            System.out.println("dupx2");
        }
        this.visitor.visitInsn(91);
    }
    
    public void dup2X1() {
        if (this.debug) {
            System.out.println("dup2_x1");
        }
        this.visitor.visitInsn(93);
    }
    
    public void dup2X2() {
        if (this.debug) {
            System.out.println("dup2_x2");
        }
        this.visitor.visitInsn(94);
    }
    
    public void store(final Type type, final int local) {
        if (this.debug) {
            System.out.println("store " + local);
        }
        this.visitor.visitVarInsn(type.getOpcode(54), local);
    }
    
    public void load(final Type type, final int local) {
        if (this.debug) {
            System.out.println("load " + local);
        }
        this.visitor.visitVarInsn(type.getOpcode(21), local);
    }
    
    public void storeInt(final int local) {
        if (this.debug) {
            System.out.println("storeInt " + local);
        }
        this.visitor.visitVarInsn(54, local);
    }
    
    public void loadInt(final int local) {
        if (this.debug) {
            System.out.println("loadInt " + local);
        }
        this.visitor.visitVarInsn(21, local);
    }
    
    public void storeObject(final int local) {
        if (this.debug) {
            System.out.println("storeObject " + local);
        }
        this.visitor.visitVarInsn(58, local);
    }
    
    public void loadObject(final int local) {
        if (this.debug) {
            System.out.println("loadObject " + local);
        }
        this.visitor.visitVarInsn(25, local);
    }
    
    public void arrayLength() {
        if (this.debug) {
            System.out.println("arrayLength");
        }
        this.visitor.visitInsn(190);
    }
    
    public void arrayLoad(final Type type) {
        if (this.debug) {
            System.out.println("arrayLoad");
        }
        this.visitor.visitInsn(type.getOpcode(46));
    }
    
    public void arrayStore(final Type type) {
        if (this.debug) {
            System.out.println("arrayStore");
        }
        this.visitor.visitInsn(type.getOpcode(79));
    }
    
    public void newArray(final Type componentType) {
        if (this.debug) {
            System.out.println("newArray");
        }
        final int sort = componentType.getSort();
        if (sort == 11) {
            throw new RuntimeException("Unsupported array type: " + componentType);
        }
        if (sort == 10 || sort == 9) {
            this.visitor.visitTypeInsn(189, componentType.getInternalName());
        }
        else {
            int type = 0;
            switch (sort) {
                case 1: {
                    type = 4;
                    break;
                }
                case 3: {
                    type = 8;
                    break;
                }
                case 4: {
                    type = 9;
                    break;
                }
                case 5: {
                    type = 10;
                    break;
                }
                case 7: {
                    type = 11;
                    break;
                }
                case 6: {
                    type = 6;
                    break;
                }
                case 8: {
                    type = 7;
                    break;
                }
                default: {
                    throw new RuntimeException("Unsupported array type: " + componentType);
                }
            }
            this.visitor.visitIntInsn(188, type);
        }
    }
    
    public void newArray(final Class componentType) {
        if (this.debug) {
            System.out.println("newArray " + componentType.getName());
        }
        this.visitor.visitTypeInsn(188, ZenTypeUtil.internal(componentType));
    }
    
    public void checkCast(final Class newClass) {
        if (this.debug) {
            System.out.println("checkCast " + newClass.getName());
        }
        this.visitor.visitTypeInsn(192, ZenTypeUtil.signature(newClass));
    }
    
    public void checkCast(final String newClass) {
        if (this.debug) {
            System.out.println("checkCast " + newClass);
        }
        this.visitor.visitTypeInsn(192, newClass);
    }
    
    public void iNeg() {
        if (this.debug) {
            System.out.println("iNeg");
        }
        this.visitor.visitInsn(116);
    }
    
    public void iAdd() {
        if (this.debug) {
            System.out.println("iAdd");
        }
        this.visitor.visitInsn(96);
    }
    
    public void iSub() {
        if (this.debug) {
            System.out.println("iSub");
        }
        this.visitor.visitInsn(100);
    }
    
    public void iMul() {
        if (this.debug) {
            System.out.println("iMul");
        }
        this.visitor.visitInsn(104);
    }
    
    public void iDiv() {
        if (this.debug) {
            System.out.println("iDiv");
        }
        this.visitor.visitInsn(108);
    }
    
    public void iRem() {
        if (this.debug) {
            System.out.println("iRem");
        }
        this.visitor.visitInsn(112);
    }
    
    public void iAnd() {
        if (this.debug) {
            System.out.println("iAnd");
        }
        this.visitor.visitInsn(126);
    }
    
    public void iOr() {
        if (this.debug) {
            System.out.println("iOr");
        }
        this.visitor.visitInsn(128);
    }
    
    public void iXor() {
        if (this.debug) {
            System.out.println("iXor");
        }
        this.visitor.visitInsn(130);
    }
    
    public void iNot() {
        if (this.debug) {
            System.out.println("iNot");
        }
        this.visitor.visitInsn(2);
        this.visitor.visitInsn(130);
    }
    
    public void iXorVs1() {
        if (this.debug) {
            System.out.println("iXor against '1'");
        }
        this.visitor.visitInsn(4);
        this.visitor.visitInsn(130);
    }
    
    public void iShr() {
        if (this.debug) {
            System.out.println("iShr");
        }
        this.visitor.visitInsn(122);
    }
    
    public void iShl() {
        if (this.debug) {
            System.out.println("iShl");
        }
        this.visitor.visitInsn(120);
    }
    
    public void lNeg() {
        if (this.debug) {
            System.out.println("lNeg");
        }
        this.visitor.visitInsn(117);
    }
    
    public void lAdd() {
        if (this.debug) {
            System.out.println("lAdd");
        }
        this.visitor.visitInsn(97);
    }
    
    public void lSub() {
        if (this.debug) {
            System.out.println("lSub");
        }
        this.visitor.visitInsn(101);
    }
    
    public void lMul() {
        if (this.debug) {
            System.out.println("lMul");
        }
        this.visitor.visitInsn(105);
    }
    
    public void lDiv() {
        if (this.debug) {
            System.out.println("lDiv");
        }
        this.visitor.visitInsn(109);
    }
    
    public void lRem() {
        if (this.debug) {
            System.out.println("lRem");
        }
        this.visitor.visitInsn(113);
    }
    
    public void lAnd() {
        if (this.debug) {
            System.out.println("lAnd");
        }
        this.visitor.visitInsn(127);
    }
    
    public void lOr() {
        if (this.debug) {
            System.out.println("lOr");
        }
        this.visitor.visitInsn(129);
    }
    
    public void lXor() {
        if (this.debug) {
            System.out.println("lXor");
        }
        this.visitor.visitInsn(131);
    }
    
    public void lNot() {
        if (this.debug) {
            System.out.println("lNot");
        }
        this.constant(-1L);
        this.lXor();
    }
    
    public void lShr() {
        if (this.debug) {
            System.out.println("lShr");
        }
        this.visitor.visitInsn(123);
    }
    
    public void lShl() {
        if (this.debug) {
            System.out.println("lShl");
        }
        this.visitor.visitInsn(121);
    }
    
    public void fNeg() {
        if (this.debug) {
            System.out.println("fNeg");
        }
        this.visitor.visitInsn(118);
    }
    
    public void fAdd() {
        if (this.debug) {
            System.out.println("fAdd");
        }
        this.visitor.visitInsn(98);
    }
    
    public void fSub() {
        if (this.debug) {
            System.out.println("fSub");
        }
        this.visitor.visitInsn(102);
    }
    
    public void fMul() {
        if (this.debug) {
            System.out.println("fMul");
        }
        this.visitor.visitInsn(106);
    }
    
    public void fDiv() {
        if (this.debug) {
            System.out.println("fDiv");
        }
        this.visitor.visitInsn(110);
    }
    
    public void fRem() {
        if (this.debug) {
            System.out.println("fRem");
        }
        this.visitor.visitInsn(114);
    }
    
    public void dNeg() {
        if (this.debug) {
            System.out.println("dNeg");
        }
        this.visitor.visitInsn(119);
    }
    
    public void dAdd() {
        if (this.debug) {
            System.out.println("dAdd");
        }
        this.visitor.visitInsn(99);
    }
    
    public void dSub() {
        if (this.debug) {
            System.out.println("dSub");
        }
        this.visitor.visitInsn(103);
    }
    
    public void dMul() {
        if (this.debug) {
            System.out.println("dMul");
        }
        this.visitor.visitInsn(107);
    }
    
    public void dDiv() {
        if (this.debug) {
            System.out.println("dDiv");
        }
        this.visitor.visitInsn(111);
    }
    
    public void dRem() {
        if (this.debug) {
            System.out.println("dRem");
        }
        this.visitor.visitInsn(115);
    }
    
    public void iinc(final int local) {
        this.iinc(local, 1);
    }
    
    public void iinc(final int local, final int increment) {
        if (this.debug) {
            System.out.println("iinc " + local + " + " + increment);
        }
        this.visitor.visitIincInsn(local, increment);
    }
    
    public void i2b() {
        if (this.debug) {
            System.out.println("i2b");
        }
        this.visitor.visitInsn(145);
    }
    
    public void i2s() {
        if (this.debug) {
            System.out.println("i2s");
        }
        this.visitor.visitInsn(147);
    }
    
    public void i2l() {
        if (this.debug) {
            System.out.println("i2l");
        }
        this.visitor.visitInsn(133);
    }
    
    public void i2f() {
        if (this.debug) {
            System.out.println("i2f");
        }
        this.visitor.visitInsn(134);
    }
    
    public void i2d() {
        if (this.debug) {
            System.out.println("i2d");
        }
        this.visitor.visitInsn(135);
    }
    
    public void l2i() {
        if (this.debug) {
            System.out.println("l2i");
        }
        this.visitor.visitInsn(136);
    }
    
    public void l2f() {
        if (this.debug) {
            System.out.println("l2f");
        }
        this.visitor.visitInsn(137);
    }
    
    public void l2d() {
        if (this.debug) {
            System.out.println("l2d");
        }
        this.visitor.visitInsn(138);
    }
    
    public void f2i() {
        if (this.debug) {
            System.out.println("f2i");
        }
        this.visitor.visitInsn(139);
    }
    
    public void f2l() {
        if (this.debug) {
            System.out.println("f2l");
        }
        this.visitor.visitInsn(140);
    }
    
    public void f2d() {
        if (this.debug) {
            System.out.println("f2d");
        }
        this.visitor.visitInsn(141);
    }
    
    public void d2i() {
        if (this.debug) {
            System.out.println("d2i");
        }
        this.visitor.visitInsn(142);
    }
    
    public void d2l() {
        if (this.debug) {
            System.out.println("d2l");
        }
        this.visitor.visitInsn(143);
    }
    
    public void d2f() {
        if (this.debug) {
            System.out.println("d2f");
        }
        this.visitor.visitInsn(144);
    }
    
    public void lCmp() {
        if (this.debug) {
            System.out.println("lCmp");
        }
        this.visitor.visitInsn(148);
    }
    
    public void fCmp() {
        if (this.debug) {
            System.out.println("fCmp");
        }
        this.visitor.visitInsn(149);
    }
    
    public void dCmp() {
        if (this.debug) {
            System.out.println("dCmp");
        }
        this.visitor.visitInsn(151);
    }
    
    public void instanceOf(final String clsName) {
        if (this.debug) {
            System.out.println("instanceOf " + clsName);
        }
        this.visitor.visitTypeInsn(193, clsName);
    }
    
    public void invokeStatic(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("invokeStatic " + owner + '.' + name + descriptor);
        }
        if (owner == null) {
            throw new IllegalArgumentException("owner cannot be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        if (descriptor == null) {
            throw new IllegalArgumentException("descriptor cannot be null");
        }
        this.visitor.visitMethodInsn(184, owner, name, descriptor, false);
    }
    
    public void invokeStatic(final Class owner, final String name, final Class result, final Class... arguments) {
        final StringBuilder descriptor = new StringBuilder();
        descriptor.append('(');
        for (final Class argument : arguments) {
            descriptor.append(ZenTypeUtil.signature(argument));
        }
        descriptor.append(')');
        descriptor.append((result == null) ? Character.valueOf('V') : ZenTypeUtil.signature(result));
        if (this.debug) {
            System.out.println("invokeStatic " + ZenTypeUtil.internal(owner) + '.' + name + (Object)descriptor);
        }
        this.visitor.visitMethodInsn(184, ZenTypeUtil.internal(owner), name, descriptor.toString(), false);
    }
    
    public void invokeSpecial(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("invokeSpecial " + owner + '.' + name + descriptor);
        }
        this.visitor.visitMethodInsn(183, owner, name, descriptor, false);
    }
    
    public void invoke(final Class owner, final String name, final Class result, final Class... arguments) {
        if (owner.isInterface()) {
            this.invokeInterface(owner, name, result, arguments);
        }
        else {
            this.invokeVirtual(owner, name, result, arguments);
        }
    }
    
    public void invokeVirtual(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("invokeVirtual " + owner + '.' + name + descriptor);
        }
        this.visitor.visitMethodInsn(182, owner, name, descriptor, false);
    }
    
    public void invokeVirtual(final Class owner, final String name, final Class result, final Class... arguments) {
        final StringBuilder descriptor = new StringBuilder();
        descriptor.append('(');
        for (final Class argument : arguments) {
            descriptor.append(ZenTypeUtil.signature(argument));
        }
        descriptor.append(')');
        descriptor.append((result == null) ? Character.valueOf('V') : ZenTypeUtil.signature(result));
        if (this.debug) {
            System.out.println("invokeVirtual " + owner + '.' + name + (Object)descriptor);
        }
        this.visitor.visitMethodInsn(182, ZenTypeUtil.internal(owner), name, descriptor.toString(), false);
    }
    
    public void invokeInterface(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("invokeInterface " + owner + '.' + name + descriptor);
        }
        this.visitor.visitMethodInsn(185, owner, name, descriptor, true);
    }
    
    public void invokeInterface(final Class owner, final String name, final Class result, final Class... arguments) {
        final StringBuilder descriptor = new StringBuilder();
        descriptor.append('(');
        for (final Class argument : arguments) {
            descriptor.append(ZenTypeUtil.signature(argument));
        }
        descriptor.append(')');
        descriptor.append((result == null) ? Character.valueOf('V') : ZenTypeUtil.signature(result));
        if (this.debug) {
            System.out.println("invokeInterface " + owner + '.' + name + (Object)descriptor);
        }
        this.visitor.visitMethodInsn(185, ZenTypeUtil.internal(owner), name, descriptor.toString(), true);
    }
    
    public void newObject(final Class type) {
        if (this.debug) {
            System.out.println("newObject " + type.getName());
        }
        this.visitor.visitTypeInsn(187, ZenTypeUtil.internal(type));
    }
    
    public void newObject(final String type) {
        if (this.debug) {
            System.out.println("newObject " + type);
        }
        this.visitor.visitTypeInsn(187, type);
    }
    
    public void construct(final Class type, final Class... arguments) {
        final StringBuilder descriptor = new StringBuilder();
        descriptor.append('(');
        for (final Class argument : arguments) {
            descriptor.append(ZenTypeUtil.signature(argument));
        }
        descriptor.append(")V");
        if (this.debug) {
            System.out.println("invokeSpecial " + ZenTypeUtil.internal(type) + ".<init>" + (Object)descriptor);
        }
        this.visitor.visitMethodInsn(183, ZenTypeUtil.internal(type), "<init>", descriptor.toString(), false);
    }
    
    public void construct(final String type, final String... arguments) {
        final StringBuilder descriptor = new StringBuilder();
        descriptor.append('(');
        for (final String argument : arguments) {
            descriptor.append(argument);
        }
        descriptor.append(")V");
        if (this.debug) {
            System.out.println("invokeSpecial " + type + ".<init>" + (Object)descriptor);
        }
        this.visitor.visitMethodInsn(183, type, "<init>", descriptor.toString(), false);
    }
    
    public void goTo(final Label lbl) {
        if (this.debug) {
            System.out.println("goTo " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(167, lbl);
    }
    
    public void ifEQ(final Label lbl) {
        if (this.debug) {
            System.out.println("ifEQ " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(153, lbl);
    }
    
    public void ifNE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifNE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(154, lbl);
    }
    
    public void ifLT(final Label lbl) {
        if (this.debug) {
            System.out.println("ifLT " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(155, lbl);
    }
    
    public void ifGT(final Label lbl) {
        if (this.debug) {
            System.out.println("ifGT " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(157, lbl);
    }
    
    public void ifGE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifGE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(156, lbl);
    }
    
    public void ifLE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifLE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(158, lbl);
    }
    
    public void ifICmpLE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpLE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(164, lbl);
    }
    
    public void ifICmpGE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpGE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(162, lbl);
    }
    
    public void ifICmpEQ(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpEQ " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(159, lbl);
    }
    
    public void ifICmpNE(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpNE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(160, lbl);
    }
    
    public void ifICmpGT(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpGT " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(163, lbl);
    }
    
    public void ifICmpLT(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpLT " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(161, lbl);
    }
    
    public void ifACmpEq(final Label lbl) {
        if (this.debug) {
            System.out.println("ifICmpEQ " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(165, lbl);
    }
    
    public void ifACmpNe(final Label lbl) {
        if (this.debug) {
            System.out.println("ifACmpNE " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(166, lbl);
    }
    
    public void ifNull(final Label lbl) {
        if (this.debug) {
            System.out.println("ifNull " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(198, lbl);
    }
    
    public void ifNonNull(final Label lbl) {
        if (this.debug) {
            System.out.println("ifNonNull " + this.getLabelName(lbl));
        }
        this.visitor.visitJumpInsn(199, lbl);
    }
    
    public void ret() {
        if (this.debug) {
            System.out.println("ret");
        }
        this.visitor.visitInsn(177);
    }
    
    public void returnType(final Type type) {
        if (this.debug) {
            System.out.println("return " + type.getDescriptor());
        }
        this.visitor.visitInsn(type.getOpcode(172));
    }
    
    public void returnInt() {
        if (this.debug) {
            System.out.println("ireturn");
        }
        this.visitor.visitInsn(172);
    }
    
    public void returnObject() {
        if (this.debug) {
            System.out.println("areturn");
        }
        this.visitor.visitInsn(176);
    }
    
    public void getField(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("getField " + owner + '.' + name + ":" + descriptor);
        }
        this.visitor.visitFieldInsn(180, owner, name, descriptor);
    }
    
    public void getField(final Class owner, final String name, final Class descriptor) {
        if (this.debug) {
            System.out.println("getField " + owner.getName() + '.' + name + ":" + descriptor.getName());
        }
        this.visitor.visitFieldInsn(180, ZenTypeUtil.internal(owner), name, ZenTypeUtil.signature(descriptor));
    }
    
    public void putField(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("putField " + owner + '.' + name + ":" + descriptor);
        }
        this.visitor.visitFieldInsn(181, owner, name, descriptor);
    }
    
    public void putField(final Class owner, final String name, final Class descriptor) {
        if (this.debug) {
            System.out.println("putField " + owner.getName() + '.' + name + ":" + descriptor.getName());
        }
        this.visitor.visitFieldInsn(181, ZenTypeUtil.internal(owner), name, ZenTypeUtil.signature(descriptor));
    }
    
    public void getStaticField(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("getStatic " + owner + '.' + name + ":" + descriptor);
        }
        this.visitor.visitFieldInsn(178, owner, name, descriptor);
    }
    
    public void getStaticField(final Class owner, final Field field) {
        if (this.debug) {
            System.out.println("getField " + owner.getName() + '.' + field.getName() + ":" + ZenTypeUtil.signature(field.getType()));
        }
        this.visitor.visitFieldInsn(178, ZenTypeUtil.internal(owner), field.getName(), ZenTypeUtil.signature(field.getType()));
    }
    
    public void putStaticField(final String owner, final String name, final String descriptor) {
        if (this.debug) {
            System.out.println("putStatic " + owner + '.' + name + ":" + descriptor);
        }
        this.visitor.visitFieldInsn(179, owner, name, descriptor);
    }
    
    public void putStaticField(final Class owner, final Field field) {
        if (this.debug) {
            System.out.println("putStatic " + owner.getName() + '.' + field.getName() + ":" + ZenTypeUtil.signature(field.getType()));
        }
        this.visitor.visitFieldInsn(179, ZenTypeUtil.internal(owner), field.getName(), ZenTypeUtil.signature(field.getType()));
    }
    
    public void aThrow() {
        this.visitor.visitInsn(191);
    }
    
    public void position(final ZenPosition position) {
        final Label label = new Label();
        this.visitor.visitLabel(label);
        this.visitor.visitLineNumber(position.getLine(), label);
    }
    
    public void swap() {
        if (this.debug) {
            System.out.println("swap");
        }
        this.visitor.visitInsn(95);
    }
    
    public void swapLargeLower() {
        if (this.debug) {
            System.out.println("Custom: swapLargeLower");
        }
        this.dupX2();
        this.pop();
    }
    
    private String getLabelName(final Label lbl) {
        if (this.labelNames == null) {
            this.labelNames = new HashMap<Label, String>();
        }
        if (!this.labelNames.containsKey(lbl)) {
            this.labelNames.put(lbl, "L" + this.labelIndex++);
        }
        return this.labelNames.get(lbl);
    }
}
