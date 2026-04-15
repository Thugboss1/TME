// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterBase;
import java.util.List;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.IEntityLivingData;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocaster;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterEldritch;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemAutocasterPlacer extends ItemTABase
{
    public ItemAutocasterPlacer() {
        super(new String[] { "normal", "eldritch" });
        this.func_77627_a(true);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final boolean replace = world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos);
        final BlockPos loc = replace ? pos : pos.func_177972_a(side);
        if (!player.func_175151_a(loc, side, player.func_184586_b(hand))) {
            return EnumActionResult.PASS;
        }
        final double x = loc.func_177958_n();
        final double y = loc.func_177956_o();
        final double z = loc.func_177952_p();
        final List<Entity> occupied = world.func_72872_a((Class)Entity.class, new AxisAlignedBB(x, y, z, x + 1.0, y + 1.0, z + 1.0));
        if (!occupied.isEmpty()) {
            return EnumActionResult.PASS;
        }
        EntityAutocasterBase entity = null;
        if (player.func_184586_b(hand).func_77960_j() == 1) {
            entity = new EntityAutocasterEldritch(world);
        }
        else {
            entity = new EntityAutocaster(world);
            ((EntityAutocaster)entity).setOwner((Entity)player);
        }
        entity.func_70107_b(Math.floor(x) + 0.5, Math.floor(y), Math.floor(z) + 0.5);
        entity.setFacing(side);
        if (!MinecraftForge.EVENT_BUS.post((Event)new LivingSpawnEvent.SpecialSpawn((EntityLiving)entity, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v, (MobSpawnerBaseLogic)null))) {
            if (entity instanceof EntityAutocasterEldritch) {
                ((EntityAutocasterEldritch)entity).onInitialSpawn(world.func_175649_E(entity.func_180425_c()), null, true);
            }
            else {
                entity.func_180482_a(world.func_175649_E(entity.func_180425_c()), (IEntityLivingData)null);
            }
            if (world.func_72838_d((Entity)entity)) {
                world.func_184133_a((EntityPlayer)null, loc, SoundEvents.field_187710_m, SoundCategory.BLOCKS, 0.75f, 0.8f);
                if (!player.func_184812_l_()) {
                    player.func_184586_b(hand).func_190918_g(1);
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77960_j() == 1 && !TAConfig.disableCreativeOnlyText.getValue()) {
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
        }
    }
}
