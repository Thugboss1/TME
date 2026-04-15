// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.imc;

import appeng.api.features.IGrinderRecipe;
import appeng.api.features.IGrinderRecipeBuilder;
import appeng.api.features.IGrinderRegistry;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.IIMCProcessor;

public class IMCGrinder implements IIMCProcessor
{
    @Override
    public void process(final FMLInterModComms.IMCMessage m) {
        final NBTTagCompound msg = m.getNBTValue();
        final NBTTagCompound inTag = (NBTTagCompound)msg.func_74781_a("in");
        final NBTTagCompound outTag = (NBTTagCompound)msg.func_74781_a("out");
        final ItemStack in = new ItemStack(inTag);
        final ItemStack out = new ItemStack(outTag);
        final int turns = msg.func_74762_e("turns");
        if (in.func_190926_b()) {
            throw new IllegalStateException("invalid input");
        }
        if (out.func_190926_b()) {
            throw new IllegalStateException("invalid output");
        }
        if (msg.func_74764_b("optional")) {
            final NBTTagCompound optionalTag = (NBTTagCompound)msg.func_74781_a("optional");
            final ItemStack optional = new ItemStack(optionalTag);
            if (optional.func_190926_b()) {
                throw new IllegalStateException("invalid optional");
            }
            final float chance = msg.func_74760_g("chance");
            final IGrinderRegistry grinderRegistry = AEApi.instance().registries().grinder();
            final IGrinderRecipeBuilder builder = grinderRegistry.builder();
            final IGrinderRecipe grinderRecipe = builder.withInput(in).withOutput(out).withFirstOptional(optional, chance).withTurns(turns).build();
            grinderRegistry.addRecipe(grinderRecipe);
        }
        else {
            final IGrinderRegistry grinderRegistry2 = AEApi.instance().registries().grinder();
            final IGrinderRecipeBuilder builder2 = grinderRegistry2.builder();
            final IGrinderRecipe grinderRecipe2 = builder2.withInput(in).withOutput(out).withTurns(turns).build();
            grinderRegistry2.addRecipe(grinderRecipe2);
        }
    }
}
