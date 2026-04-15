// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.entity.SharedMonsterAttributes;
import ic2.api.item.ElectricItem;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.util.StackUtil;
import ic2.core.IC2;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import java.util.Set;
import java.util.EnumSet;
import ic2.core.ref.ItemName;
import ic2.core.IHitSoundOverride;

public class ItemElectricToolChainsaw extends ItemElectricTool implements IHitSoundOverride
{
    public ItemElectricToolChainsaw() {
        super(ItemName.chainsaw, 100, HarvestLevel.Iron, EnumSet.of(ToolClass.Axe, ToolClass.Sword, ToolClass.Shears));
        this.maxCharge = 30000;
        this.transferLimit = 100;
        this.tier = 1;
        this.field_77864_a = 12.0f;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (world.field_72995_K) {
            return super.func_77659_a(world, player, hand);
        }
        if (IC2.keyboard.isModeSwitchKeyDown(player)) {
            final NBTTagCompound compoundTag = StackUtil.getOrCreateNbtData(StackUtil.get(player, hand));
            if (compoundTag.func_74767_n("disableShear")) {
                compoundTag.func_74757_a("disableShear", false);
                IC2.platform.messagePlayer(player, "ic2.tooltip.mode", "ic2.tooltip.mode.normal");
            }
            else {
                compoundTag.func_74757_a("disableShear", true);
                IC2.platform.messagePlayer(player, "ic2.tooltip.mode", "ic2.tooltip.mode.noShear");
            }
        }
        return super.func_77659_a(world, player, hand);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        if (slot != EntityEquipmentSlot.MAINHAND) {
            return (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        }
        final Multimap<String, AttributeModifier> ret = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (ElectricItem.manager.canUse(stack, this.operationEnergyCost)) {
            ret.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemElectricToolChainsaw.field_185050_h, "Tool modifier", (double)this.field_185065_c, 0));
            ret.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(Item.field_111210_e, "Tool modifier", 9.0, 0));
        }
        return ret;
    }
    
    @Override
    public boolean func_77644_a(final ItemStack itemstack, final EntityLivingBase entityliving, final EntityLivingBase attacker) {
        ElectricItem.manager.use(itemstack, this.operationEnergyCost, attacker);
        if (attacker instanceof EntityPlayer && entityliving instanceof EntityCreeper && entityliving.func_110143_aJ() <= 0.0f) {
            IC2.achievements.issueAchievement((EntityPlayer)attacker, "killCreeperChainsaw");
        }
        return true;
    }
    
    @SubscribeEvent
    public void onEntityInteract(final PlayerInteractEvent.EntityInteract event) {
        if (!IC2.platform.isSimulating()) {
            return;
        }
        final Entity entity = event.getTarget();
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack itemstack = player.field_71071_by.func_70301_a(player.field_71071_by.field_70461_c);
        if (itemstack != null && itemstack.func_77973_b() == this && entity instanceof IShearable && !StackUtil.getOrCreateNbtData(itemstack).func_74767_n("disableShear") && ElectricItem.manager.use(itemstack, this.operationEnergyCost, (EntityLivingBase)player)) {
            final IShearable target = (IShearable)entity;
            final World world = entity.func_130014_f_();
            final BlockPos pos = new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            if (target.isShearable(itemstack, (IBlockAccess)world, pos)) {
                final List<ItemStack> drops = target.onSheared(itemstack, (IBlockAccess)world, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemstack));
                for (final ItemStack stack : drops) {
                    final EntityItem func_70099_a;
                    final EntityItem ent = func_70099_a = entity.func_70099_a(stack, 1.0f);
                    func_70099_a.field_70181_x += ItemElectricToolChainsaw.field_77697_d.nextFloat() * 0.05f;
                    final EntityItem entityItem = ent;
                    entityItem.field_70159_w += (ItemElectricToolChainsaw.field_77697_d.nextFloat() - ItemElectricToolChainsaw.field_77697_d.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = ent;
                    entityItem2.field_70179_y += (ItemElectricToolChainsaw.field_77697_d.nextFloat() - ItemElectricToolChainsaw.field_77697_d.nextFloat()) * 0.1f;
                }
            }
        }
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        if (!IC2.platform.isSimulating()) {
            return false;
        }
        if (StackUtil.getOrCreateNbtData(itemstack).func_74767_n("disableShear")) {
            return false;
        }
        final World world = player.func_130014_f_();
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block instanceof IShearable) {
            final IShearable target = (IShearable)block;
            if (target.isShearable(itemstack, (IBlockAccess)world, pos) && ElectricItem.manager.use(itemstack, this.operationEnergyCost, (EntityLivingBase)player)) {
                final List<ItemStack> drops = target.onSheared(itemstack, (IBlockAccess)world, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemstack));
                for (final ItemStack stack : drops) {
                    StackUtil.dropAsEntity(world, pos, stack);
                }
                player.func_71064_a(StatList.func_188055_a(block), 1);
                world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 11);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getHitSoundForBlock(final EntityPlayerSP player, final World world, final BlockPos pos, final ItemStack stack) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getBreakSoundForBlock(final EntityPlayerSP player, final World world, final BlockPos pos, final ItemStack stack) {
        return null;
    }
    
    @Override
    protected String getIdleSound(final EntityLivingBase player, final ItemStack stack) {
        return "Tools/Chainsaw/ChainsawIdle.ogg";
    }
    
    @Override
    protected String getStopSound(final EntityLivingBase player, final ItemStack stack) {
        return "Tools/Chainsaw/ChainsawStop.ogg";
    }
}
