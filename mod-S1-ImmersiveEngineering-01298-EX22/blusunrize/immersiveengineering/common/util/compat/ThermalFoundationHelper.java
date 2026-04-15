// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.lang.reflect.Field;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;

public class ThermalFoundationHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        OreDictionary.registerOre("crystalSlag", new ItemStack((Item)IEContent.itemMaterial, 1, 7));
        ChemthrowerHandler.registerEffect("coal", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 100, 0));
        ChemthrowerHandler.registerFlammable("coal");
        ChemthrowerHandler.registerEffect("crude_oil", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(IEPotions.flammable, 140, 0), new PotionEffect(MobEffects.field_76440_q, 80, 1) }));
        ChemthrowerHandler.registerFlammable("crude_oil");
        ChemthrowerHandler.registerEffect("refined_oil", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 100, 1));
        ChemthrowerHandler.registerFlammable("refined_oil");
        ChemthrowerHandler.registerEffect("resin", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.sticky, 100, 1));
        ChemthrowerHandler.registerEffect("tree_oil", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 120, 0));
        ChemthrowerHandler.registerFlammable("tree_oil");
        ChemthrowerHandler.registerEffect("redstone", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.conductive, 100, 1));
        ChemthrowerHandler.registerEffect("glowstone", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(MobEffects.field_188423_x, 120, 0), new PotionEffect(MobEffects.field_76424_c, 120, 0), new PotionEffect(MobEffects.field_76430_j, 120, 0) }));
        ChemthrowerHandler.registerEffect("ender", new ChemthrowerHandler.ChemthrowerEffect_RandomTeleport(null, 0.0f, 1.0f));
        try {
            final Class c_DamageHelper = Class.forName("cofh.lib.util.helpers.DamageHelper");
            final DamageSource pyrotheum = (DamageSource)c_DamageHelper.getDeclaredField("pyrotheum").get(null);
            final Field f_explodeCreepers = Class.forName("cofh.thermalfoundation.fluid.BlockFluidPyrotheum").getDeclaredField("effect");
            f_explodeCreepers.setAccessible(true);
            if (f_explodeCreepers.get(null)) {
                ChemthrowerHandler.registerEffect("pyrotheum", new ChemthrowerHandler.ChemthrowerEffect_Damage(pyrotheum, 3.0f) {
                    @Override
                    public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
                        super.applyToEntity(target, shooter, thrower, fluid);
                        if (target instanceof EntityCreeper) {
                            target.func_130014_f_().func_72876_a((Entity)target, target.field_70165_t, target.field_70163_u, target.field_70161_v, 6.0f, target.func_130014_f_().func_82736_K().func_82766_b("mobGriefing"));
                            target.func_70106_y();
                        }
                    }
                });
            }
            else {
                ChemthrowerHandler.registerEffect("pyrotheum", new ChemthrowerHandler.ChemthrowerEffect_Damage(pyrotheum, 3.0f));
            }
            final DamageSource cryotheum = (DamageSource)c_DamageHelper.getDeclaredField("cryotheum").get(null);
            ChemthrowerHandler.registerEffect("cryotheum", new ChemthrowerHandler.ChemthrowerEffect_Potion(cryotheum, 2.0f, MobEffects.field_76421_d, 50, 3));
        }
        catch (final Exception ex) {}
        ChemthrowerHandler.registerEffect("aerotheum", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(MobEffects.field_76441_p, 60, 0), new PotionEffect(MobEffects.field_76427_o, 300, 0) }));
        ChemthrowerHandler.registerEffect("petrotheum", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(MobEffects.field_76422_e, 300, 2), new PotionEffect(MobEffects.field_76439_r, 300, 0), new PotionEffect(MobEffects.field_76429_m, 300, 1) }) {
            @Override
            public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
                final IBlockState state = world.func_180495_p(mop.func_178782_a());
                if (state.func_177230_c() == Blocks.field_150348_b || state.func_177230_c() == Blocks.field_150347_e || state.func_177230_c() == Blocks.field_150417_aV || state.func_177230_c() == Blocks.field_150341_Y) {
                    world.func_175656_a(mop.func_178782_a(), Blocks.field_150351_n.func_176223_P());
                }
            }
        });
        ChemthrowerHandler.registerEffect("mana", new ChemthrowerHandler.ChemthrowerEffect_RandomTeleport(null, 0.0f, 0.01f));
        final Item itemPhyto = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thermalfoundation:fertilizer"));
        if (itemPhyto != null) {
            BelljarHandler.registerItemFertilizer(new BelljarHandler.ItemFertilizerHandler() {
                @Override
                public boolean isValid(@Nullable final ItemStack fertilizer) {
                    return !fertilizer.func_190926_b() && fertilizer.func_77973_b() == itemPhyto;
                }
                
                @Override
                public float getGrowthMultiplier(final ItemStack fertilizer, final ItemStack seed, final ItemStack soil, final TileEntity tile) {
                    return BelljarHandler.solidFertilizerModifier * (1.5f + 0.25f * fertilizer.func_77960_j());
                }
            });
        }
    }
    
    @Override
    public void postInit() {
    }
}
