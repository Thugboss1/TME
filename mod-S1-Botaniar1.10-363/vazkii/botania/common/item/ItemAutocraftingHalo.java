// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ItemAutocraftingHalo extends ItemCraftingHalo
{
    private static final ResourceLocation glowTexture;
    
    public ItemAutocraftingHalo() {
        super("autocraftingHalo");
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int pos, final boolean equipped) {
        super.func_77663_a(stack, world, entity, pos, equipped);
        if (entity instanceof EntityPlayer && !equipped) {
            final EntityPlayer player = (EntityPlayer)entity;
            final IItemHandler inv = ItemCraftingHalo.getFakeInv(player);
            for (int i = 1; i < 12; ++i) {
                this.tryCraft(player, stack, i, false, inv, false);
            }
        }
    }
    
    @Override
    public ResourceLocation getGlowResource() {
        return ItemAutocraftingHalo.glowTexture;
    }
    
    static {
        glowTexture = new ResourceLocation("botania:textures/misc/glow1.png");
    }
}
