// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import ic2.core.init.Localization;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.EnumRarity;
import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.block.Block;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import com.chocohead.gravisuite.Gravisuite;
import ic2.core.IC2;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import ic2.core.util.StackUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.base.CaseFormat;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import ic2.core.ref.ItemName;
import ic2.core.item.tool.HarvestLevel;
import net.minecraft.block.material.Material;
import ic2.core.item.tool.ItemDrill;

public class ItemAdvancedDrill extends ItemDrill
{
    protected static final Material[] MATERIALS;
    protected static final String NAME = "advancedDrill";
    
    public ItemAdvancedDrill() {
        super((ItemName)null, 160, HarvestLevel.Iridium, 45000, 500, 2, DrillMode.NORMAL.drillSpeed);
        ((ItemAdvancedDrill)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", "advancedDrill"))).func_77655_b("advancedDrill");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("gravisuite:" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, "advancedDrill"), (String)null));
    }
    
    public static DrillMode readDrillMode(final ItemStack stack) {
        return DrillMode.getFromID(StackUtil.getOrCreateNbtData(stack).func_74762_e("toolMode"));
    }
    
    public static DrillMode readNextDrillMode(final ItemStack stack) {
        return DrillMode.getFromID(StackUtil.getOrCreateNbtData(stack).func_74762_e("toolMode") + 1);
    }
    
    public static void saveDrillMode(final ItemStack stack, final DrillMode mode) {
        StackUtil.getOrCreateNbtData(stack).func_74768_a("toolMode", mode.ordinal());
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (IC2.keyboard.isModeSwitchKeyDown(player)) {
            final ItemStack stack = StackUtil.get(player, hand);
            if (!world.field_72995_K) {
                final DrillMode mode = readNextDrillMode(stack);
                saveDrillMode(stack, mode);
                Gravisuite.messagePlayer(player, "gravisuite.advancedDrill.mode", mode.colour, mode.translationName);
                this.field_77864_a = mode.drillSpeed;
                this.operationEnergyCost = mode.energyCost;
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public static Collection<BlockPos> getBrokenBlocks(final EntityPlayer player, final RayTraceResult ray) {
        return getBrokenBlocks(player, ray.func_178782_a(), ray.field_178784_b);
    }
    
    protected static Collection<BlockPos> getBrokenBlocks(final EntityPlayer player, final BlockPos pos, final EnumFacing side) {
        assert side != null;
        int xMove;
        int zMove;
        int yMove = zMove = (xMove = 1);
        switch (side.func_176740_k()) {
            case X: {
                xMove = 0;
                break;
            }
            case Y: {
                yMove = 0;
                break;
            }
            case Z: {
                zMove = 0;
                break;
            }
        }
        final World world = player.field_70170_p;
        final Collection<BlockPos> list = new ArrayList<BlockPos>(9);
        for (int x = pos.func_177958_n() - xMove; x <= pos.func_177958_n() + xMove; ++x) {
            for (int y = pos.func_177956_o() - yMove; y <= pos.func_177956_o() + yMove; ++y) {
                for (int z = pos.func_177952_p() - zMove; z <= pos.func_177952_p() + zMove; ++z) {
                    final BlockPos potential = new BlockPos(x, y, z);
                    if (canBlockBeMined(world, potential, player, false)) {
                        list.add(potential);
                    }
                }
            }
        }
        return list;
    }
    
    protected static boolean canBlockBeMined(final World world, final BlockPos pos, final EntityPlayer player, final boolean skipEffectivity) {
        final IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c().canHarvestBlock((IBlockAccess)world, pos, player) && (skipEffectivity || isEffective(state.func_185904_a())) && state.func_185903_a(player, world, pos) != 0.0f;
    }
    
    protected static boolean isEffective(final Material material) {
        for (final Material option : ItemAdvancedDrill.MATERIALS) {
            if (material == option) {
                return true;
            }
        }
        return false;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world;
        if (readDrillMode(stack) == DrillMode.BIG_HOLES && !(world = player.field_70170_p).field_72995_K) {
            final Collection<BlockPos> blocks = getBrokenBlocks(player, this.func_77621_a(world, player, true));
            if (!blocks.contains(pos) && canBlockBeMined(world, pos, player, true)) {
                blocks.add(pos);
            }
            boolean powerRanOut = false;
            for (final BlockPos blockPos : blocks) {
                if (!ItemGraviTool.hasNecessaryPower(stack, this.operationEnergyCost, player)) {
                    powerRanOut = true;
                    break;
                }
                if (!world.func_175667_e(blockPos)) {
                    continue;
                }
                final IBlockState state = world.func_180495_p(blockPos);
                final Block block = state.func_177230_c();
                if (block.isAir(state, (IBlockAccess)world, blockPos)) {
                    continue;
                }
                int experience;
                if (player instanceof EntityPlayerMP) {
                    experience = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, blockPos);
                    if (experience < 0) {
                        return false;
                    }
                }
                else {
                    experience = 0;
                }
                block.func_176208_a(world, blockPos, state, player);
                if (player.func_184812_l_()) {
                    if (block.removedByPlayer(state, world, blockPos, player, false)) {
                        block.func_176206_d(world, blockPos, state);
                    }
                }
                else {
                    if (block.removedByPlayer(state, world, blockPos, player, true)) {
                        block.func_176206_d(world, blockPos, state);
                        block.func_180657_a(world, player, blockPos, state, world.func_175625_s(blockPos), stack);
                        if (experience > 0) {
                            block.func_180637_b(world, blockPos, experience);
                        }
                    }
                    stack.func_179548_a(world, state, blockPos, player);
                }
                world.func_175718_b(2001, blockPos, Block.func_176210_f(state));
                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, blockPos));
            }
            if (powerRanOut) {
                IC2.platform.messagePlayer(player, "gravisuite.advancedDrill.ranOut", new Object[0]);
            }
            return true;
        }
        return super.onBlockStartBreak(stack, pos, player);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextFormatting.GOLD + Localization.translate("gravisuite.advancedDrill.mode", new Object[] { TextFormatting.WHITE + Localization.translate(readDrillMode(stack).translationName) }));
    }
    
    static {
        MATERIALS = new Material[] { Material.field_151576_e, Material.field_151577_b, Material.field_151578_c, Material.field_151595_p, Material.field_151571_B };
    }
    
    public enum DrillMode
    {
        NORMAL(TextFormatting.DARK_GREEN, 35.0f, 160.0), 
        LOW_POWER(TextFormatting.GOLD, 16.0f, 80.0), 
        FINE(TextFormatting.AQUA, 10.0f, 50.0), 
        BIG_HOLES(TextFormatting.LIGHT_PURPLE, 16.0f, 160.0);
        
        public final String translationName;
        public final TextFormatting colour;
        public final double energyCost;
        public final float drillSpeed;
        private static final DrillMode[] VALUES;
        
        private DrillMode(final TextFormatting colour, final float speed, final double energyCost) {
            this.translationName = "gravisuite.advancedDrill." + CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, this.name());
            this.energyCost = energyCost;
            this.drillSpeed = speed;
            this.colour = colour;
        }
        
        public static DrillMode getFromID(final int ID) {
            return DrillMode.VALUES[ID % DrillMode.VALUES.length];
        }
        
        static {
            VALUES = values();
        }
    }
}
