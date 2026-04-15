// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.imc;

import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.IIMCProcessor;

public class IMCMatterCannon implements IIMCProcessor
{
    @Override
    public void process(final FMLInterModComms.IMCMessage m) {
        final NBTTagCompound msg = m.getNBTValue();
        final NBTTagCompound item = (NBTTagCompound)msg.func_74781_a("item");
        final ItemStack ammo = new ItemStack(item);
        final double weight = msg.func_74769_h("weight");
        if (ammo.func_190926_b()) {
            throw new IllegalStateException("invalid item in message " + m);
        }
        AEApi.instance().registries().matterCannon().registerAmmo(ammo, weight);
    }
}
