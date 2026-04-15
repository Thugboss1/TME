// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import javax.annotation.Nullable;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityDrawerAttributes
{
    @CapabilityInject(IDrawerAttributes.class)
    public static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IDrawerAttributes.class, (Capability.IStorage)new DefaultStorage(), (Callable)BasicDrawerAttributes::new);
    }
    
    static {
        CapabilityDrawerAttributes.DRAWER_ATTRIBUTES_CAPABILITY = null;
    }
    
    private static class DefaultStorage implements Capability.IStorage<IDrawerAttributes>
    {
        @Nullable
        public NBTBase writeNBT(final Capability<IDrawerAttributes> capability, final IDrawerAttributes instance, final EnumFacing side) {
            if (instance instanceof INBTSerializable) {
                return ((INBTSerializable)instance).serializeNBT();
            }
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("lockedPop", instance.isItemLocked(LockAttribute.LOCK_POPULATED));
            tag.func_74757_a("lockedEmpty", instance.isItemLocked(LockAttribute.LOCK_EMPTY));
            tag.func_74757_a("concealed", instance.isConcealed());
            tag.func_74757_a("void", instance.isVoid());
            tag.func_74757_a("quant", instance.isShowingQuantity());
            tag.func_74757_a("unlimited", instance.isUnlimitedStorage());
            tag.func_74757_a("vending", instance.isUnlimitedVending());
            return (NBTBase)tag;
        }
        
        public void readNBT(final Capability<IDrawerAttributes> capability, final IDrawerAttributes instance, final EnumFacing side, final NBTBase nbt) {
            if (instance instanceof INBTSerializable) {
                final INBTSerializable<NBTBase> serializer = (INBTSerializable<NBTBase>)instance;
                serializer.deserializeNBT(nbt);
                return;
            }
            if (!(instance instanceof IDrawerAttributesModifiable)) {
                throw new RuntimeException("IDrawerAttributes instance does not implement IDrawerAttributesModifiable");
            }
            final IDrawerAttributesModifiable modifiable = (IDrawerAttributesModifiable)instance;
            final NBTTagCompound tag = (NBTTagCompound)nbt;
            modifiable.setItemLocked(LockAttribute.LOCK_POPULATED, tag.func_74767_n("lockedPop"));
            modifiable.setItemLocked(LockAttribute.LOCK_EMPTY, tag.func_74767_n("lockedEmpty"));
            modifiable.setIsConcealed(tag.func_74767_n("concealed"));
            modifiable.setIsVoid(tag.func_74767_n("void"));
            modifiable.setIsShowingQuantity(tag.func_74767_n("quant"));
            modifiable.setIsUnlimitedStorage(tag.func_74767_n("unlimited"));
            modifiable.setIsUnlimitedVending(tag.func_74767_n("vending"));
        }
    }
}
