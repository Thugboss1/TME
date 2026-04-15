// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.EnumRarity;
import net.minecraft.block.Block;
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
import ic2.api.item.ElectricItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import com.chocohead.gravisuite.Gravisuite;
import ic2.core.init.Localization;
import net.minecraft.util.text.TextFormatting;
import ic2.core.util.StackUtil;
import ic2.core.IC2;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.CaseFormat;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import ic2.core.ref.ItemName;
import java.util.EnumSet;
import ic2.core.item.tool.ToolClass;
import ic2.core.item.tool.HarvestLevel;
import ic2.core.item.tool.ItemElectricTool;

public class ItemAdvancedChainsaw extends ItemElectricTool
{
    protected static final String NAME = "advancedChainsaw";
    
    public ItemAdvancedChainsaw() {
        super((ItemName)null, 100, HarvestLevel.Iron, (Set)EnumSet.of(ToolClass.Axe, ToolClass.Sword, ToolClass.Shears));
        ((ItemAdvancedChainsaw)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", "advancedChainsaw"))).func_77655_b("advancedChainsaw");
        this.maxCharge = 45000;
        this.transferLimit = 500;
        this.tier = 2;
        this.field_77864_a = 30.0f;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("gravisuite:" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, "advancedChainsaw"), (String)null));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (!world.field_72995_K && IC2.keyboard.isModeSwitchKeyDown(player)) {
            final ItemStack stack = StackUtil.get(player, hand);
            final NBTTagCompound nbt = StackUtil.getOrCreateNbtData(stack);
            if (nbt.func_74767_n("disableShear")) {
                nbt.func_74757_a("disableShear", false);
                Gravisuite.messagePlayer(player, "gravisuite.advancedChainsaw.shear", TextFormatting.DARK_GREEN, Localization.translate("gravisuite.message.on"));
            }
            else {
                nbt.func_74757_a("disableShear", true);
                Gravisuite.messagePlayer(player, "gravisuite.advancedChainsaw.shear", TextFormatting.DARK_RED, Localization.translate("gravisuite.message.off"));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        ElectricItem.manager.use(stack, this.operationEnergyCost, attacker);
        if (attacker instanceof EntityPlayer && target instanceof EntityCreeper && target.func_110143_aJ() <= 0.0f) {
            IC2.achievements.issueAchievement((EntityPlayer)attacker, "killCreeperChainsaw");
        }
        return true;
    }
    
    @SubscribeEvent
    public void onEntityInteract(final PlayerInteractEvent.EntityInteract event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        final Entity entity = event.getTarget();
        final ItemStack stack = player.field_71071_by.func_70301_a(player.field_71071_by.field_70461_c);
        if (stack != null && stack.func_77973_b() == this && entity instanceof IShearable && !StackUtil.getOrCreateNbtData(stack).func_74767_n("disableShear") && ElectricItem.manager.use(stack, this.operationEnergyCost, (EntityLivingBase)player)) {
            final IShearable target = (IShearable)entity;
            final BlockPos pos = new BlockPos(entity);
            if (target.isShearable(stack, (IBlockAccess)entity.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)entity.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                for (final ItemStack drop : drops) {
                    final EntityItem func_70099_a;
                    final EntityItem item = func_70099_a = entity.func_70099_a(drop, 1.0f);
                    func_70099_a.field_70181_x += ItemAdvancedChainsaw.field_77697_d.nextFloat() * 0.05f;
                    final EntityItem entityItem = item;
                    entityItem.field_70159_w += (ItemAdvancedChainsaw.field_77697_d.nextFloat() - ItemAdvancedChainsaw.field_77697_d.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = item;
                    entityItem2.field_70179_y += (ItemAdvancedChainsaw.field_77697_d.nextFloat() - ItemAdvancedChainsaw.field_77697_d.nextFloat()) * 0.1f;
                }
            }
        }
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        if (world.field_72995_K) {
            return false;
        }
        if (StackUtil.getOrCreateNbtData(stack).func_74767_n("disableShear")) {
            return false;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (block instanceof IShearable) {
            final IShearable target = (IShearable)block;
            if (target.isShearable(stack, (IBlockAccess)world, pos) && ElectricItem.manager.use(stack, this.operationEnergyCost, (EntityLivingBase)player)) {
                final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)world, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                for (final ItemStack drop : drops) {
                    StackUtil.dropAsEntity(world, pos, drop);
                }
                player.func_71064_a(StatList.func_188055_a(block), 1);
            }
        }
        return false;
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (StackUtil.getOrCreateNbtData(stack).func_74767_n("disableShear")) {
            tooltip.add(TextFormatting.DARK_RED + Localization.translate("gravisuite.advancedChainsaw.shear", new Object[] { Localization.translate("gravisuite.message.off") }));
        }
        else {
            tooltip.add(TextFormatting.DARK_GREEN + Localization.translate("gravisuite.advancedChainsaw.shear", new Object[] { Localization.translate("gravisuite.message.on") }));
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        if (slot != EntityEquipmentSlot.MAINHAND) {
            return (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        }
        final Multimap<String, AttributeModifier> ret = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (ElectricItem.manager.canUse(stack, this.operationEnergyCost)) {
            ret.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemAdvancedChainsaw.field_185050_h, "Tool modifier", (double)this.field_185065_c, 0));
            ret.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(Item.field_111210_e, "Tool modifier", 13.0, 0));
        }
        return ret;
    }
    
    protected String getIdleSound(final EntityLivingBase player, final ItemStack stack) {
        return "Tools/Chainsaw/ChainsawIdle.ogg";
    }
    
    protected String getStopSound(final EntityLivingBase player, final ItemStack stack) {
        return "Tools/Chainsaw/ChainsawStop.ogg";
    }
}
