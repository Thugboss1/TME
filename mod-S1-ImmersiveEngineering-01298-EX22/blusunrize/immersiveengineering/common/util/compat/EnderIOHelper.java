// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.item.EntityItem;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.entity.Entity;
import java.util.function.BiConsumer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.common.IERecipes;

public class EnderIOHelper extends IECompatModule
{
    public static final String EIO_MAGNET_NBT = "EIOpuller";
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
        IERecipes.addOreDictArcAlloyingRecipe("ingotElectricalSteel", 1, "Iron", 400, 512, "dustCoal", "itemSilicon");
        IERecipes.addOreDictArcAlloyingRecipe("ingotEnergeticAlloy", 1, "Gold", 200, 512, "dustRedstone", "dustGlowstone");
        IERecipes.addOreDictArcAlloyingRecipe("ingotPhaseGold", 1, "EnergeticAlloy", 200, 512, Items.field_151079_bi);
        IERecipes.addOreDictArcAlloyingRecipe("ingotPhasedIron", 1, "Iron", 200, 512, Items.field_151079_bi);
        IERecipes.addOreDictArcAlloyingRecipe("ingotConductiveIron", 1, "Iron", 100, 512, "dustRedstone");
        IERecipes.addOreDictArcAlloyingRecipe("ingotDarkSteel", 1, "Iron", 400, 512, "dustCoal", "obsidian");
        IERecipes.addOreDictArcAlloyingRecipe("ingotSoularium", 1, "Gold", 200, 512, Blocks.field_150425_aM);
    }
    
    @Override
    public void init() {
        ChemthrowerHandler.registerEffect("nutrient_distillation", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, MobEffects.field_76431_k, 80, 1));
        ChemthrowerHandler.registerEffect("liquid_sunshine", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(MobEffects.field_188423_x, 200, 0), new PotionEffect(MobEffects.field_188424_y, 40, 0) }));
        ChemthrowerHandler.registerEffect("cloud_seed_concentrated", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, MobEffects.field_76440_q, 40, 0));
        ChemthrowerHandler.registerEffect("vapor_of_levity", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, MobEffects.field_188424_y, 80, 2));
        ConveyorHandler.registerMagnetSupression(new BiConsumer<Entity, ConveyorHandler.IConveyorTile>() {
            @Override
            public void accept(final Entity entity, final ConveyorHandler.IConveyorTile iConveyorTile) {
                if (entity instanceof EntityItem) {
                    final NBTTagCompound data = entity.getEntityData();
                    final long pos = ((TileEntity)iConveyorTile).func_174877_v().func_177986_g();
                    if (!data.func_74764_b("EIOpuller") || data.func_74763_f("EIOpuller") != pos) {
                        data.func_74772_a("EIOpuller", pos);
                    }
                }
            }
        }, new BiConsumer<Entity, ConveyorHandler.IConveyorTile>() {
            @Override
            public void accept(final Entity entity, final ConveyorHandler.IConveyorTile iConveyorTile) {
                if (entity instanceof EntityItem) {
                    entity.getEntityData().func_82580_o("EIOpuller");
                }
            }
        });
    }
    
    @Override
    public void postInit() {
    }
}
