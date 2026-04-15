// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import net.minecraft.util.math.Vec3i;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.UUID;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;

public class EldritchSpireBaseComponent extends EldritchSpireComponent
{
    public EldritchSpireBaseComponent() {
    }
    
    public EldritchSpireBaseComponent(final TemplateManager templateManager, final Template template, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        super(templateManager, template, templateName, fillBelow, position, rot, mi, wardOwner);
    }
    
    public EldritchSpireBaseComponent(final TemplateManager templateManager, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        super(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", templateName)), templateName, fillBelow, position, rot, mi, wardOwner);
    }
    
    protected boolean isEldritchBlock(final IBlockState state) {
        return state.func_177230_c() == BlocksTC.stoneEldritchTile || state.func_177230_c() == BlocksTC.slabEldritch || state.func_177230_c() == BlocksTC.doubleSlabEldritch || state.func_177230_c() == TABlocks.STAIRS_ELDRITCH_TILE;
    }
    
    protected void setWardedBlockState(final World world, final BlockPos pos, final IBlockState toPlace, final int flags) {
        world.func_180501_a(pos, toPlace, flags);
        final IWardStorage storage = (IWardStorage)world.func_175726_f(pos).getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage instanceof IWardStorageServer) {
            ((IWardStorageServer)storage).setWard(pos, this.ward, world);
        }
    }
    
    @Override
    public void onPostGeneration(final World world, final StructureBoundingBox structurebb) {
        if (structurebb.func_78884_a(this.field_74887_e)) {
            final int minY = this.field_74887_e.field_78895_b;
            final BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
            for (int x = structurebb.field_78897_a; x <= structurebb.field_78893_d; ++x) {
                for (int z = structurebb.field_78896_c; z <= structurebb.field_78892_f; ++z) {
                    mutable.func_181079_c(x, minY, z);
                    if (this.field_74887_e.func_175898_b((Vec3i)mutable) && !world.func_175623_d((BlockPos)mutable)) {
                        IBlockState place = BlocksTC.stoneAncient.func_176223_P();
                        final IBlockState above = world.func_180495_p((BlockPos)mutable);
                        if (this.isEldritchBlock(above)) {
                            place = BlocksTC.stoneEldritchTile.func_176223_P();
                        }
                        for (int y = minY - 1; y >= 0; --y) {
                            mutable.func_185336_p(y);
                            if (!world.func_175623_d((BlockPos)mutable) && !world.func_180495_p((BlockPos)mutable).func_185904_a().func_76224_d()) {
                                break;
                            }
                            this.setWardedBlockState(world, (BlockPos)mutable, place, 2);
                        }
                    }
                }
            }
        }
    }
}
