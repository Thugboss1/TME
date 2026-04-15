// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import javax.annotation.Nullable;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.block.IGrowable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.item.Item;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import gnu.trove.set.hash.THashSet;
import java.util.Set;
import gnu.trove.set.hash.TLinkedHashSet;
import net.minecraft.item.ItemTool;

public abstract class ItemToolCore extends ItemTool
{
    protected final TLinkedHashSet<String> toolClasses;
    protected final Set<String> immutableClasses;
    protected String repairIngot;
    protected THashSet<Block> field_150914_c;
    protected THashSet<Material> effectiveMaterials;
    protected int harvestLevel;
    protected boolean showInCreative;
    
    public ItemToolCore(final float baseDamage, final float attackSpeed, final Item.ToolMaterial toolMaterial) {
        super(baseDamage, attackSpeed, toolMaterial, (Set)null);
        this.toolClasses = (TLinkedHashSet<String>)new TLinkedHashSet();
        this.immutableClasses = Collections.unmodifiableSet((Set<? extends String>)this.toolClasses);
        this.repairIngot = "";
        this.field_150914_c = (THashSet<Block>)new THashSet();
        this.effectiveMaterials = (THashSet<Material>)new THashSet();
        this.showInCreative = true;
        this.harvestLevel = toolMaterial.func_77996_d();
    }
    
    public ItemToolCore setHarvestLevel(final int harvestLevel) {
        this.harvestLevel = harvestLevel;
        return this;
    }
    
    public ItemToolCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemToolCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    protected ItemToolCore addToolClass(final String string) {
        this.toolClasses.add((Object)string);
        return this;
    }
    
    protected boolean harvestBlock(final World world, final BlockPos pos, final EntityPlayer player) {
        if (world.func_175623_d(pos)) {
            return false;
        }
        EntityPlayerMP playerMP = null;
        if (player instanceof EntityPlayerMP) {
            playerMP = (EntityPlayerMP)player;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!this.toolClasses.contains((Object)state.func_177230_c().getHarvestTool(state)) && !this.canHarvestBlock(state, player.func_184614_ca())) {
            return false;
        }
        if (!ForgeHooks.canHarvestBlock(block, player, (IBlockAccess)world, pos)) {
            return false;
        }
        int xpToDrop = 0;
        if (playerMP != null) {
            xpToDrop = ForgeHooks.onBlockBreakEvent(world, playerMP.field_71134_c.func_73081_b(), playerMP, pos);
            if (xpToDrop == -1) {
                return false;
            }
        }
        if (!world.field_72995_K) {
            if (block.removedByPlayer(state, world, pos, player, !player.field_71075_bZ.field_75098_d)) {
                block.func_176206_d(world, pos, state);
                if (!player.field_71075_bZ.field_75098_d) {
                    block.func_180657_a(world, player, pos, state, world.func_175625_s(pos), player.func_184614_ca());
                    if (xpToDrop > 0) {
                        block.func_180637_b(world, pos, xpToDrop);
                    }
                }
            }
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
        }
        else {
            if (block.removedByPlayer(state, world, pos, player, !player.field_71075_bZ.field_75098_d)) {
                block.func_176206_d(world, pos, state);
            }
            Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
        }
        return true;
    }
    
    protected boolean harvestGrowable(final World world, final BlockPos pos, final EntityPlayer player) {
        if (world.func_175623_d(pos)) {
            return false;
        }
        EntityPlayerMP playerMP = null;
        if (player instanceof EntityPlayerMP) {
            playerMP = (EntityPlayerMP)player;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!(block instanceof IGrowable)) {
            return false;
        }
        final IGrowable grow = (IGrowable)block;
        if (grow.func_176473_a(world, pos, state, world.field_72995_K)) {
            return false;
        }
        if (!ForgeHooks.canHarvestBlock(block, player, (IBlockAccess)world, pos)) {
            return false;
        }
        int xpToDrop = 0;
        if (playerMP != null) {
            xpToDrop = ForgeHooks.onBlockBreakEvent(world, playerMP.field_71134_c.func_73081_b(), playerMP, pos);
            if (xpToDrop == -1) {
                return false;
            }
        }
        if (player.field_71075_bZ.field_75098_d) {
            if (!world.field_72995_K) {
                if (block.removedByPlayer(state, world, pos, player, false)) {
                    block.func_176206_d(world, pos, state);
                }
                playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
            }
            else {
                if (block.removedByPlayer(state, world, pos, player, false)) {
                    block.func_176206_d(world, pos, state);
                }
                Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
            }
        }
        if (!world.field_72995_K) {
            if (block.removedByPlayer(state, world, pos, player, true)) {
                block.func_176206_d(world, pos, state);
                block.func_180657_a(world, player, pos, state, world.func_175625_s(pos), player.func_184614_ca());
                if (xpToDrop > 0) {
                    block.func_180637_b(world, pos, xpToDrop);
                }
            }
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
        }
        else {
            if (block.removedByPlayer(state, world, pos, player, true)) {
                block.func_176206_d(world, pos, state);
            }
            Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
        }
        return true;
    }
    
    protected float getEfficiency(final ItemStack stack) {
        return this.field_77864_a;
    }
    
    protected THashSet<Block> getEffectiveBlocks(final ItemStack stack) {
        return this.field_150914_c;
    }
    
    protected THashSet<Material> getEffectiveMaterials(final ItemStack stack) {
        return this.effectiveMaterials;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return this.harvestLevel >= state.func_177230_c().getHarvestLevel(state) && this.func_150893_a(stack, state) > 1.0f;
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        if (!this.getToolClasses(stack).contains(toolClass)) {
            return -1;
        }
        return (this.harvestLevel != -1) ? this.harvestLevel : this.field_77862_b.func_77996_d();
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return (this.getEffectiveMaterials(stack).contains((Object)state.func_185904_a()) || this.getEffectiveBlocks(stack).contains((Object)state)) ? this.getEfficiency(stack) : 1.0f;
    }
    
    public String func_77861_e() {
        return super.func_77861_e().contains(":") ? super.func_77861_e().split(":", 2)[1] : super.func_77861_e();
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return this.toolClasses.isEmpty() ? super.getToolClasses(stack) : this.immutableClasses;
    }
}
