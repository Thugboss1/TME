// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.block.SoundType;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import com.brandon3055.brandonscore.lib.MultiBlockStorage;
import com.brandon3055.draconicevolution.world.EnergyCoreStructure;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3i;
import java.util.HashMap;
import net.minecraft.world.World;
import java.util.LinkedList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import com.brandon3055.brandonscore.handlers.IProcess;

public class EnergyCoreBuilder implements IProcess
{
    private final TileEnergyStorageCore core;
    private final EntityPlayer player;
    private boolean isDead;
    private Map<BlockPos, IBlockState> workList;
    private LinkedList<BlockPos> workOrder;
    private World world;
    
    public EnergyCoreBuilder(final TileEnergyStorageCore core, final EntityPlayer player) {
        this.isDead = false;
        this.workList = new HashMap<BlockPos, IBlockState>();
        this.workOrder = new LinkedList<BlockPos>();
        this.core = core;
        this.player = player;
        this.world = core.func_145831_w();
        this.buildWorkList();
    }
    
    private void buildWorkList() {
        final EnergyCoreStructure structure = this.core.coreStructure;
        final MultiBlockStorage storage = structure.getStorageForTier(this.core.tier.value);
        final BlockPos start = this.core.func_174877_v().func_177971_a((Vec3i)structure.getCoreOffset(this.core.tier.value));
        final Map<BlockPos, Block> structureBlocks = new HashMap<BlockPos, Block>();
        storage.forEachBlock(start, (key1, value) -> {
            final Map<String, Block> blockCache = new HashMap<String, Block>();
            structureBlocks.put(key1, blockCache.computeIfAbsent(value, s -> Block.func_149684_b(value)));
            return;
        });
        final World world = this.core.func_145831_w();
        for (final BlockPos key : structureBlocks.keySet()) {
            final Block targetBlock = structureBlocks.get(key);
            if (targetBlock == null) {
                continue;
            }
            if (world.func_175623_d(key)) {
                this.workList.put(key, targetBlock.func_176223_P());
            }
            else {
                final IBlockState state = world.func_180495_p(key);
                if (state.func_177230_c() != targetBlock) {
                    this.isDead = true;
                    this.player.func_145747_a(new TextComponentTranslation("ecore.de.assemble_found_invalid.txt", new Object[] { state.func_177230_c().func_149732_F(), key.toString() }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                    return;
                }
                continue;
            }
        }
        this.workOrder.addAll(this.workList.keySet());
        this.workOrder.sort(Comparator.comparingInt(value -> (int)value.func_177951_i((Vec3i)this.core.func_174877_v())));
    }
    
    public void updateProcess() {
        if (this.workOrder.isEmpty() || this.player.field_70128_L) {
            this.isDead = true;
            return;
        }
        final BlockPos pos = this.workOrder.poll();
        final IBlockState state = this.workList.get(pos);
        if (this.world.func_175623_d(pos)) {
            final ItemStack required = new ItemStack(state.func_177230_c());
            if (this.player.field_71075_bZ.field_75098_d || this.extractItem(required)) {
                this.world.func_175656_a(pos, state);
                final SoundType soundtype = state.func_177230_c().getSoundType(state, this.world, pos, (Entity)this.player);
                this.world.func_184148_a((EntityPlayer)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
            }
            else {
                this.player.func_145747_a(new TextComponentTranslation("ecore.de.assemble_missing_required.txt", new Object[] { state.func_177230_c().func_149732_F() }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                this.isDead = true;
            }
            return;
        }
        if (this.world.func_180495_p(pos).func_177230_c() == state.func_177230_c()) {
            return;
        }
        this.player.func_145747_a(new TextComponentTranslation("ecore.de.assemble_error_expected_air.txt", new Object[] { pos.toString() }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
        this.isDead = true;
    }
    
    private boolean extractItem(final ItemStack toExtract) {
        final IItemHandler handler = (IItemHandler)this.player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (handler == null) {
            return false;
        }
        for (int i = 0; i < handler.getSlots(); ++i) {
            final ItemStack inSlot = handler.getStackInSlot(i);
            if (!inSlot.func_190926_b() && inSlot.func_77973_b() == toExtract.func_77973_b()) {
                final ItemStack extracted = handler.extractItem(i, 1, false);
                if (!extracted.func_190926_b() && extracted.func_77973_b() == toExtract.func_77973_b()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
}
