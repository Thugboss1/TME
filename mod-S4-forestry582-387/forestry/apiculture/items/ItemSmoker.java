// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import forestry.api.apiculture.ApicultureCapabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.util.math.BlockPos;
import forestry.core.render.ParticleRender;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.core.items.ItemForestry;

public class ItemSmoker extends ItemForestry
{
    public ItemSmoker() {
        super(Tabs.tabApiculture);
        this.func_77625_d(1);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, worldIn, entityIn, itemSlot, isSelected);
        if (worldIn.field_72995_K && isSelected && worldIn.field_73012_v.nextInt(40) == 0) {
            addSmoke(stack, worldIn, entityIn, 1);
        }
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        super.onUsingTick(stack, player, count);
        final World world = player.field_70170_p;
        addSmoke(stack, world, (Entity)player, count % 5 + 1);
    }
    
    private static EnumHandSide getHandSide(final ItemStack stack, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            final EntityLivingBase entityLivingBase = (EntityLivingBase)entity;
            final EnumHand activeHand = entityLivingBase.func_184600_cs();
            EnumHandSide handSide = entityLivingBase.func_184591_cq();
            if (activeHand == EnumHand.OFF_HAND) {
                handSide = ((handSide == EnumHandSide.LEFT) ? EnumHandSide.RIGHT : EnumHandSide.LEFT);
            }
            return handSide;
        }
        return EnumHandSide.RIGHT;
    }
    
    private static void addSmoke(final ItemStack stack, final World world, final Entity entity, final int distance) {
        if (distance <= 0) {
            return;
        }
        final Vec3d look = entity.func_70040_Z();
        final EnumHandSide handSide = getHandSide(stack, entity);
        Vec3d handOffset;
        if (handSide == EnumHandSide.RIGHT) {
            handOffset = look.func_72431_c(new Vec3d(0.0, 1.0, 0.0));
        }
        else {
            handOffset = look.func_72431_c(new Vec3d(0.0, -1.0, 0.0));
        }
        final Vec3d lookDistance = new Vec3d(look.field_72450_a * distance, look.field_72448_b * distance, look.field_72449_c * distance);
        final Vec3d scaledOffset = handOffset.func_186678_a(1.0 / distance);
        final Vec3d smokePos = lookDistance.func_178787_e(entity.func_174791_d()).func_178787_e(scaledOffset);
        if (world.field_72995_K) {
            ParticleRender.addEntitySmokeFX(world, smokePos.field_72450_a, smokePos.field_72448_b + 1.0, smokePos.field_72449_c);
        }
        final BlockPos blockPos = new BlockPos(smokePos.field_72450_a, smokePos.field_72448_b + 1.0, smokePos.field_72449_c);
        TileUtil.actOnTile((IBlockAccess)world, blockPos, IHiveTile.class, IHiveTile::calmBees);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        playerIn.func_184598_c(handIn);
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStack);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        TileUtil.actOnTile((IBlockAccess)world, pos, IHiveTile.class, IHiveTile::calmBees);
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ICapabilityProvider() {
            public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
                return capability == ApicultureCapabilities.ARMOR_APIARIST;
            }
            
            public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
                if (capability == ApicultureCapabilities.ARMOR_APIARIST) {
                    return (T)capability.getDefaultInstance();
                }
                return null;
            }
        };
    }
}
