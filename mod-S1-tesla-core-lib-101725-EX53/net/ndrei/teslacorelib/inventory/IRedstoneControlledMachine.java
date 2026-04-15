// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;", "", "allowRedstoneControl", "", "getAllowRedstoneControl", "()Z", "redstoneControl", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "getRedstoneControl", "()Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "toggleRedstoneControl", "", "RedstoneControl", "tesla-core-lib" })
public interface IRedstoneControlledMachine
{
    boolean getAllowRedstoneControl();
    
    @NotNull
    RedstoneControl getRedstoneControl();
    
    void toggleRedstoneControl();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\b\u001a\u00020\u0000H&j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "", "(Ljava/lang/String;I)V", "canRun", "", "getter", "Lkotlin/Function0;", "", "getNext", "AlwaysActive", "RedstoneOn", "RedstoneOff", "tesla-core-lib" })
    public enum RedstoneControl
    {
        AlwaysActive, 
        RedstoneOn, 
        RedstoneOff;
        
        @NotNull
        public abstract RedstoneControl getNext();
        
        public abstract boolean canRun(@NotNull final Function0<Integer> p0);
        
        @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0016¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl$AlwaysActive;", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "canRun", "", "getter", "Lkotlin/Function0;", "", "getNext", "tesla-core-lib" })
        static final class AlwaysActive extends RedstoneControl
        {
            @NotNull
            @Override
            public RedstoneControl getNext() {
                return RedstoneControl.RedstoneOn;
            }
            
            @Override
            public boolean canRun(@NotNull final Function0<Integer> getter) {
                Intrinsics.checkParameterIsNotNull((Object)getter, "getter");
                return true;
            }
            
            AlwaysActive(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
            }
        }
        
        @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0016¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl$RedstoneOn;", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "canRun", "", "getter", "Lkotlin/Function0;", "", "getNext", "tesla-core-lib" })
        static final class RedstoneOn extends RedstoneControl
        {
            @NotNull
            @Override
            public RedstoneControl getNext() {
                return RedstoneControl.RedstoneOff;
            }
            
            @Override
            public boolean canRun(@NotNull final Function0<Integer> getter) {
                Intrinsics.checkParameterIsNotNull((Object)getter, "getter");
                return ((Number)getter.invoke()).intValue() > 0;
            }
            
            RedstoneOn(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
            }
        }
        
        @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0016¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl$RedstoneOff;", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "canRun", "", "getter", "Lkotlin/Function0;", "", "getNext", "tesla-core-lib" })
        static final class RedstoneOff extends RedstoneControl
        {
            @NotNull
            @Override
            public RedstoneControl getNext() {
                return RedstoneControl.AlwaysActive;
            }
            
            @Override
            public boolean canRun(@NotNull final Function0<Integer> getter) {
                Intrinsics.checkParameterIsNotNull((Object)getter, "getter");
                return ((Number)getter.invoke()).intValue() == 0;
            }
            
            RedstoneOff(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
            }
        }
    }
}
