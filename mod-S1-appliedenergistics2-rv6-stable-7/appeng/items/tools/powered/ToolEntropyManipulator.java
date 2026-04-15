// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.crafting.FurnaceRecipes;
import appeng.block.misc.BlockTinyTNT;
import net.minecraft.block.BlockTNT;
import net.minecraft.util.EnumFacing;
import appeng.api.util.DimensionalCoord;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.config.Actionable;
import net.minecraft.entity.EntityLivingBase;
import appeng.util.Platform;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.HashMap;
import appeng.core.AEConfig;
import appeng.util.InWorldToolOperationResult;
import java.util.Map;
import appeng.hooks.IBlockTool;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolEntropyManipulator extends AEBasePoweredItem implements IBlockTool
{
    private final Map<InWorldToolOperationIngredient, InWorldToolOperationResult> heatUp;
    private final Map<InWorldToolOperationIngredient, InWorldToolOperationResult> coolDown;
    
    public ToolEntropyManipulator() {
        super(AEConfig.instance().getEntropyManipulatorBattery());
        this.heatUp = new HashMap<InWorldToolOperationIngredient, InWorldToolOperationResult>();
        (this.coolDown = new HashMap<InWorldToolOperationIngredient, InWorldToolOperationResult>()).put(new InWorldToolOperationIngredient(Blocks.field_150348_b.func_176223_P()), new InWorldToolOperationResult(Blocks.field_150347_e.func_176223_P()));
        this.coolDown.put(new InWorldToolOperationIngredient(Blocks.field_150417_aV.func_176223_P()), new InWorldToolOperationResult(Blocks.field_150417_aV.func_176203_a(2)));
        this.coolDown.put(new InWorldToolOperationIngredient((Block)Blocks.field_150353_l, true), new InWorldToolOperationResult(Blocks.field_150343_Z.func_176223_P()));
        this.coolDown.put(new InWorldToolOperationIngredient((Block)Blocks.field_150356_k, true), new InWorldToolOperationResult(Blocks.field_150343_Z.func_176223_P()));
        this.coolDown.put(new InWorldToolOperationIngredient((Block)Blocks.field_150349_c, true), new InWorldToolOperationResult(Blocks.field_150346_d.func_176223_P()));
        final List<ItemStack> snowBalls = new ArrayList<ItemStack>();
        snowBalls.add(new ItemStack(Items.field_151126_ay));
        this.coolDown.put(new InWorldToolOperationIngredient((Block)Blocks.field_150358_i, true), new InWorldToolOperationResult(null, snowBalls));
        this.coolDown.put(new InWorldToolOperationIngredient((Block)Blocks.field_150355_j, true), new InWorldToolOperationResult(Blocks.field_150432_aD.func_176223_P()));
        this.heatUp.put(new InWorldToolOperationIngredient(Blocks.field_150432_aD.func_176223_P()), new InWorldToolOperationResult(Blocks.field_150355_j.func_176223_P()));
        this.heatUp.put(new InWorldToolOperationIngredient((Block)Blocks.field_150358_i, true), new InWorldToolOperationResult());
        this.heatUp.put(new InWorldToolOperationIngredient((Block)Blocks.field_150355_j, true), new InWorldToolOperationResult());
        this.heatUp.put(new InWorldToolOperationIngredient(Blocks.field_150433_aE, true), new InWorldToolOperationResult(Blocks.field_150358_i.func_176203_a(7)));
    }
    
    private void heat(final IBlockState state, final World w, final BlockPos pos) {
        InWorldToolOperationResult r = this.heatUp.get(new InWorldToolOperationIngredient(state));
        if (r == null) {
            r = this.heatUp.get(new InWorldToolOperationIngredient(state.func_177230_c(), true));
        }
        if (r.getBlockState() != null) {
            w.func_180501_a(pos, r.getBlockState(), 3);
        }
        else {
            w.func_175698_g(pos);
        }
        if (r.getDrops() != null) {
            Platform.spawnDrops(w, pos, r.getDrops());
        }
    }
    
    private boolean canHeat(final IBlockState state) {
        InWorldToolOperationResult r = this.heatUp.get(new InWorldToolOperationIngredient(state));
        if (r == null) {
            r = this.heatUp.get(new InWorldToolOperationIngredient(state.func_177230_c(), true));
        }
        return r != null;
    }
    
    private void cool(final IBlockState state, final World w, final BlockPos pos) {
        InWorldToolOperationResult r = this.coolDown.get(new InWorldToolOperationIngredient(state));
        if (r == null) {
            r = this.coolDown.get(new InWorldToolOperationIngredient(state.func_177230_c(), true));
        }
        if (r.getBlockState() != null) {
            w.func_180501_a(pos, r.getBlockState(), 3);
        }
        else {
            w.func_175698_g(pos);
        }
        if (r.getDrops() != null) {
            Platform.spawnDrops(w, pos, r.getDrops());
        }
    }
    
    private boolean canCool(final IBlockState state) {
        InWorldToolOperationResult r = this.coolDown.get(new InWorldToolOperationIngredient(state));
        if (r == null) {
            r = this.coolDown.get(new InWorldToolOperationIngredient(state.func_177230_c(), true));
        }
        return r != null;
    }
    
    public boolean func_77644_a(final ItemStack item, final EntityLivingBase target, final EntityLivingBase hitter) {
        if (this.getAECurrentPower(item) > 1600.0) {
            this.extractAEPower(item, 1600.0, Actionable.MODULATE);
            target.func_70015_d(8);
        }
        return false;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer p, final EnumHand hand) {
        final RayTraceResult target = this.func_77621_a(w, p, true);
        if (target == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)p.func_184586_b(hand));
        }
        if (target.field_72313_a == RayTraceResult.Type.BLOCK) {
            final IBlockState state = w.func_180495_p(target.func_178782_a());
            if ((state.func_185904_a() == Material.field_151587_i || state.func_185904_a() == Material.field_151586_h) && Platform.hasPermissions(new DimensionalCoord(w, target.func_178782_a()), p)) {
                this.func_180614_a(p, w, target.func_178782_a(), hand, EnumFacing.UP, 0.0f, 0.0f, 0.0f);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer p, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.onItemUse(p.func_184586_b(hand), p, w, pos, hand, side, hitX, hitY, hitZ);
    }
    
    @Override
    public EnumActionResult onItemUse(final ItemStack item, final EntityPlayer p, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.getAECurrentPower(item) > 1600.0) {
            if (!p.func_175151_a(pos, side, item)) {
                return EnumActionResult.FAIL;
            }
            final IBlockState state = w.func_180495_p(pos);
            final Block blockID = state.func_177230_c();
            if (p.func_70093_af()) {
                if (this.canCool(state)) {
                    this.extractAEPower(item, 1600.0, Actionable.MODULATE);
                    this.cool(state, w, pos);
                    return EnumActionResult.SUCCESS;
                }
            }
            else {
                if (blockID instanceof BlockTNT) {
                    w.func_175698_g(pos);
                    ((BlockTNT)blockID).func_180692_a(w, pos, state, (EntityLivingBase)p);
                    return EnumActionResult.SUCCESS;
                }
                if (blockID instanceof BlockTinyTNT) {
                    w.func_175698_g(pos);
                    ((BlockTinyTNT)blockID).startFuse(w, pos, (EntityLivingBase)p);
                    return EnumActionResult.SUCCESS;
                }
                if (this.canHeat(state)) {
                    this.extractAEPower(item, 1600.0, Actionable.MODULATE);
                    this.heat(state, w, pos);
                    return EnumActionResult.SUCCESS;
                }
                final ItemStack[] stack = Platform.getBlockDrops(w, pos);
                final List<ItemStack> out = new ArrayList<ItemStack>();
                boolean hasFurnaceable = false;
                boolean canFurnaceable = true;
                for (final ItemStack i : stack) {
                    final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(i);
                    if (!result.func_190926_b()) {
                        if (result.func_77973_b() instanceof ItemBlock && Block.func_149634_a(result.func_77973_b()) == blockID && result.func_77973_b().getDamage(result) == blockID.func_176201_c(state)) {
                            canFurnaceable = false;
                        }
                        hasFurnaceable = true;
                        out.add(result);
                    }
                    else {
                        canFurnaceable = false;
                        out.add(i);
                    }
                }
                if (hasFurnaceable && canFurnaceable) {
                    this.extractAEPower(item, 1600.0, Actionable.MODULATE);
                    final InWorldToolOperationResult or = InWorldToolOperationResult.getBlockOperationResult(out.toArray(new ItemStack[out.size()]));
                    w.func_184148_a(p, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, SoundEvents.field_187649_bu, SoundCategory.PLAYERS, 1.0f, ToolEntropyManipulator.field_77697_d.nextFloat() * 0.4f + 0.8f);
                    if (or.getBlockState() == null) {
                        w.func_180501_a(pos, Platform.AIR_BLOCK.func_176223_P(), 3);
                    }
                    else {
                        w.func_180501_a(pos, or.getBlockState(), 3);
                    }
                    if (or.getDrops() != null) {
                        Platform.spawnDrops(w, pos, or.getDrops());
                    }
                    return EnumActionResult.SUCCESS;
                }
                final BlockPos offsetPos = pos.func_177972_a(side);
                if (!p.func_175151_a(offsetPos, side, item)) {
                    return EnumActionResult.FAIL;
                }
                if (w.func_175623_d(offsetPos)) {
                    this.extractAEPower(item, 1600.0, Actionable.MODULATE);
                    w.func_184148_a(p, offsetPos.func_177958_n() + 0.5, offsetPos.func_177956_o() + 0.5, offsetPos.func_177952_p() + 0.5, SoundEvents.field_187649_bu, SoundCategory.PLAYERS, 1.0f, ToolEntropyManipulator.field_77697_d.nextFloat() * 0.4f + 0.8f);
                    w.func_175656_a(offsetPos, Blocks.field_150480_ab.func_176223_P());
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    private static class InWorldToolOperationIngredient
    {
        private final IBlockState state;
        private final boolean blockOnly;
        
        public InWorldToolOperationIngredient(final IBlockState state) {
            this.state = state;
            this.blockOnly = false;
        }
        
        public InWorldToolOperationIngredient(final Block blk, final boolean b) {
            this.state = blk.func_176223_P();
            this.blockOnly = b;
        }
        
        @Override
        public int hashCode() {
            return this.state.func_177230_c().hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final InWorldToolOperationIngredient other = (InWorldToolOperationIngredient)obj;
            return this.state == other.state && this.blockOnly && this.state.func_177230_c() == other.state.func_177230_c();
        }
    }
}
