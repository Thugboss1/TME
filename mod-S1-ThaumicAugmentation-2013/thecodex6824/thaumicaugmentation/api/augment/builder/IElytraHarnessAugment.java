// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;

public interface IElytraHarnessAugment extends IAugment
{
    boolean isCosmetic();
    
    @SideOnly(Side.CLIENT)
    default int getCosmeticItemTint() {
        return -1;
    }
    
    @SideOnly(Side.CLIENT)
    default void render(final ItemStack stack, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
    }
    
    @SideOnly(Side.CLIENT)
    default void renderFlightParticles(final ItemStack stack, final RenderPlayer renderer, final ModelBiped base, final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
    }
}
