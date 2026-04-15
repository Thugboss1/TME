// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.fluid;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockManaFluid extends BlockFluidClassic implements IModelReg
{
    public BlockManaFluid() {
        super(ModFluid.fluidMana, Material.field_151586_h);
        this.setRegistryName(new ResourceLocation("extrabotany", "fluidedmana"));
        this.func_149647_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.func_149663_c("fluidedmana");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final String location = "extrabotany:fluid_mana";
        final Item itemFluid = Item.func_150898_a((Block)this);
        ModelLoader.setCustomMeshDefinition(itemFluid, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                return new ModelResourceLocation("extrabotany:fluid_mana", "fluid");
            }
        });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation("extrabotany:fluid_mana", "fluid");
            }
        });
    }
}
