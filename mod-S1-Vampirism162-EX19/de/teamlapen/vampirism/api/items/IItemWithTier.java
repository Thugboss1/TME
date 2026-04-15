// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.item.ItemArmor;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.util.IStringSerializable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IItemWithTier
{
    TIER getTier(@Nonnull final ItemStack p0);
    
    @Nonnull
    ItemStack setTier(@Nonnull final ItemStack p0, final TIER p1);
    
    public enum TIER implements IStringSerializable
    {
        NORMAL, 
        ENHANCED, 
        ULTIMATE;
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class SimpleMeshDefinition implements ItemMeshDefinition
    {
        private final ResourceLocation base;
        
        public SimpleMeshDefinition(final ResourceLocation base) {
            this.base = base;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            return new ModelResourceLocation(this.base, "tier=" + ((IItemWithTier)stack.func_77973_b()).getTier(stack));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class ArmorMeshDefinition implements ItemMeshDefinition
    {
        private final ResourceLocation base;
        
        public ArmorMeshDefinition(final ResourceLocation base) {
            this.base = base;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            final String tier = ((IItemWithTier)stack.func_77973_b()).getTier(stack).func_176610_l();
            final String part = ((ItemArmor)stack.func_77973_b()).field_77881_a.func_188450_d();
            return new ModelResourceLocation(this.base, "part=" + part + "_" + tier);
        }
    }
}
