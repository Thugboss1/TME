// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.Rotation;
import net.minecraft.util.Mirror;
import java.util.Map;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.inventory.IInventory;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.Vec3i;
import java.util.UUID;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import javax.annotation.Nullable;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.template.Template;

public class EldritchSpireTemplate extends Template
{
    protected Template wrapped;
    
    public EldritchSpireTemplate(final Template wrappedTemplate) {
        this.wrapped = wrappedTemplate;
    }
    
    public void func_189960_a(final World world, final BlockPos pos, @Nullable final ITemplateProcessor templateProcessor, final PlacementSettings placement, final int flags) {
        this.addBlocksToWorld(world, pos, new VanillaToAdvancedTemplateProcessor(templateProcessor), placement, flags, IWardStorageServer.NIL_UUID);
    }
    
    public void addBlocksToWorld(final World world, final BlockPos pos, final IAdvancedTemplateProcessor templateProcessor, final PlacementSettings placement, final int flags, final UUID ward) {
        final BlockPos size = this.wrapped.func_186259_a();
        if ((!this.wrapped.field_186270_a.isEmpty() || (!placement.func_186221_e() && !this.wrapped.field_186271_b.isEmpty())) && size.func_177958_n() >= 1 && size.func_177956_o() >= 1 && size.func_177952_p() >= 1) {
            final Block replaced = placement.func_186219_f();
            final StructureBoundingBox bb = placement.func_186213_g();
            for (Template.BlockInfo info : this.wrapped.field_186270_a) {
                final BlockPos blockpos = func_186266_a(placement, info.field_186242_a).func_177971_a((Vec3i)pos);
                if (bb != null && !bb.func_175898_b((Vec3i)blockpos)) {
                    continue;
                }
                info = templateProcessor.func_189943_a(world, blockpos, info);
                if (info == null) {
                    continue;
                }
                final Block block = info.field_186243_b.func_177230_c();
                if ((replaced != null && replaced == block) || (placement.func_186227_h() && block == Blocks.field_185779_df) || (bb != null && !bb.func_175898_b((Vec3i)blockpos))) {
                    continue;
                }
                IBlockState state = info.field_186243_b.func_185902_a(placement.func_186212_b());
                state = state.func_185907_a(placement.func_186215_c());
                if (info.field_186244_c != null) {
                    final TileEntity tile = world.func_175625_s(blockpos);
                    if (tile != null) {
                        if (tile instanceof IInventory) {
                            ((IInventory)tile).func_174888_l();
                        }
                        world.func_180501_a(blockpos, Blocks.field_180401_cv.func_176223_P(), 4);
                    }
                }
                if (!world.func_180501_a(blockpos, state, flags)) {
                    continue;
                }
                if (info.field_186244_c != null) {
                    final TileEntity tile = world.func_175625_s(blockpos);
                    if (tile != null) {
                        info.field_186244_c.func_74768_a("x", blockpos.func_177958_n());
                        info.field_186244_c.func_74768_a("y", blockpos.func_177956_o());
                        info.field_186244_c.func_74768_a("z", blockpos.func_177952_p());
                        tile.func_145839_a(info.field_186244_c);
                        tile.func_189668_a(placement.func_186212_b());
                        tile.func_189667_a(placement.func_186215_c());
                        final IWardStorage storage = (IWardStorage)world.func_175726_f(blockpos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                        if (storage instanceof IWardStorageServer) {
                            ((IWardStorageServer)storage).clearWard(blockpos, world);
                        }
                    }
                }
                if (!ward.equals(IWardStorageServer.NIL_UUID) && templateProcessor.shouldBlockBeWarded(world, pos, info)) {
                    final IWardStorage storage2 = (IWardStorage)world.func_175726_f(blockpos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (!(storage2 instanceof IWardStorageServer)) {
                        continue;
                    }
                    ((IWardStorageServer)storage2).setWard(blockpos, ward, world);
                }
                else {
                    if (templateProcessor.shouldBlockBeWarded(world, pos, info)) {
                        continue;
                    }
                    final IWardStorage storage2 = (IWardStorage)world.func_175726_f(blockpos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (!(storage2 instanceof IWardStorageServer)) {
                        continue;
                    }
                    ((IWardStorageServer)storage2).clearWard(blockpos, world);
                }
            }
            for (final Template.BlockInfo info : this.wrapped.field_186270_a) {
                if (replaced == null || replaced != info.field_186243_b.func_177230_c()) {
                    final BlockPos position = func_186266_a(placement, info.field_186242_a).func_177971_a((Vec3i)pos);
                    if ((bb != null && !bb.func_175898_b((Vec3i)position)) || info.field_186244_c == null) {
                        continue;
                    }
                    final TileEntity tile2 = world.func_175625_s(position);
                    if (tile2 == null) {
                        continue;
                    }
                    tile2.func_70296_d();
                }
            }
            if (!placement.func_186221_e()) {
                this.wrapped.func_186263_a(world, pos, placement.func_186212_b(), placement.func_186215_c(), bb);
            }
        }
    }
    
    public BlockPos func_186262_a(final PlacementSettings placementIn, final BlockPos p_186262_2_, final PlacementSettings p_186262_3_, final BlockPos p_186262_4_) {
        return this.wrapped.func_186262_a(placementIn, p_186262_2_, p_186262_3_, p_186262_4_);
    }
    
    public String func_186261_b() {
        return this.wrapped.func_186261_b();
    }
    
    public Map<BlockPos, String> func_186258_a(final BlockPos pos, final PlacementSettings placementIn) {
        return this.wrapped.func_186258_a(pos, placementIn);
    }
    
    public BlockPos func_186259_a() {
        return this.wrapped.func_186259_a();
    }
    
    public BlockPos func_189961_a(final BlockPos p_189961_1_, final Mirror p_189961_2_, final Rotation p_189961_3_) {
        return this.wrapped.func_189961_a(p_189961_1_, p_189961_2_, p_189961_3_);
    }
    
    public void func_186256_b(final NBTTagCompound compound) {
        this.wrapped.func_186256_b(compound);
    }
    
    public void func_186252_a(final String authorIn) {
        this.wrapped.func_186252_a(authorIn);
    }
    
    public void func_186254_a(final World worldIn, final BlockPos startPos, final BlockPos size, final boolean takeEntities, @Nullable final Block toIgnore) {
        this.wrapped.func_186254_a(worldIn, startPos, size, takeEntities, toIgnore);
    }
    
    public BlockPos func_186257_a(final Rotation rotationIn) {
        return this.wrapped.func_186257_a(rotationIn);
    }
    
    public NBTTagCompound func_189552_a(final NBTTagCompound nbt) {
        return this.wrapped.func_189552_a(nbt);
    }
    
    public static class VanillaToAdvancedTemplateProcessor implements IAdvancedTemplateProcessor
    {
        protected ITemplateProcessor wrap;
        
        public VanillaToAdvancedTemplateProcessor(@Nullable final ITemplateProcessor vanilla) {
            this.wrap = vanilla;
        }
        
        @Nullable
        public Template.BlockInfo func_189943_a(final World world, final BlockPos pos, final Template.BlockInfo blockInfo) {
            return (this.wrap != null) ? this.wrap.func_189943_a(world, pos, blockInfo) : blockInfo;
        }
        
        @Override
        public boolean shouldBlockBeWarded(final World world, final BlockPos pos, final Template.BlockInfo blockInfo) {
            return blockInfo.field_186244_c == null;
        }
    }
}
