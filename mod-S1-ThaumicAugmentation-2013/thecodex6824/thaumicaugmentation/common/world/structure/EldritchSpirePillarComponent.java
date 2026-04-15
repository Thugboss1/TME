// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.UUID;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;

public class EldritchSpirePillarComponent extends EldritchSpireBaseComponent
{
    protected PillarType type;
    
    public EldritchSpirePillarComponent() {
    }
    
    public EldritchSpirePillarComponent(final TemplateManager templateManager, final Template template, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner, final PillarType pillar) {
        super(templateManager, template, templateName, fillBelow, position, rot, mi, wardOwner);
        this.type = pillar;
    }
    
    public EldritchSpirePillarComponent(final TemplateManager templateManager, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner, final PillarType pillar) {
        super(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", templateName)), templateName, fillBelow, position, rot, mi, wardOwner);
        this.type = pillar;
    }
    
    protected boolean isReplaceable(final World world, final BlockPos pos) {
        if (world.func_175623_d(pos)) {
            return true;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_185904_a().func_76224_d()) {
            return true;
        }
        if (state.func_177230_c() == TABlocks.STONE) {
            final ITAStoneType.StoneType type = (ITAStoneType.StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE);
            return type == ITAStoneType.StoneType.STONE_VOID || type == ITAStoneType.StoneType.STONE_TAINT_NODECAY || type == ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY;
        }
        return false;
    }
    
    @Override
    public void onPostGeneration(final World world, final StructureBoundingBox structurebb) {
        super.onPostGeneration(world, structurebb);
        if (structurebb.func_78884_a(this.field_74887_e)) {
            boolean maxX = false;
            boolean maxZ = false;
            final Rotation rot = this.field_186177_b.func_186215_c();
            switch (rot) {
                case NONE: {
                    maxX = true;
                    maxZ = true;
                    break;
                }
                case CLOCKWISE_90: {
                    maxZ = true;
                    break;
                }
                case COUNTERCLOCKWISE_90: {
                    maxX = true;
                    break;
                }
            }
            switch (this.field_186177_b.func_186212_b()) {
                case FRONT_BACK: {
                    if (rot == Rotation.CLOCKWISE_90 || rot == Rotation.COUNTERCLOCKWISE_90) {
                        maxZ = !maxZ;
                        break;
                    }
                    maxX = !maxX;
                    break;
                }
                case LEFT_RIGHT: {
                    if (rot == Rotation.NONE || rot == Rotation.CLOCKWISE_180) {
                        maxZ = !maxZ;
                        break;
                    }
                    maxX = !maxX;
                    break;
                }
            }
            switch (this.type) {
                case GENERIC: {
                    final int posX = maxX ? (this.field_74887_e.field_78893_d - this.field_74887_e.func_78883_b() / 2) : (this.field_74887_e.field_78897_a + this.field_74887_e.func_78883_b() / 2);
                    final int posZ = maxZ ? (this.field_74887_e.field_78892_f - this.field_74887_e.func_78880_d() / 2) : (this.field_74887_e.field_78896_c + this.field_74887_e.func_78880_d() / 2);
                    final BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(posX, this.field_74887_e.field_78894_e, posZ);
                    final BlockPos center = mutable.func_185334_h();
                    for (int x = structurebb.field_78897_a; x <= structurebb.field_78893_d; ++x) {
                        for (int z = structurebb.field_78896_c; z <= structurebb.field_78892_f; ++z) {
                            mutable.func_181079_c(x, this.field_74887_e.field_78894_e, z);
                            if (this.field_74887_e.func_175898_b((Vec3i)mutable) && !world.func_175623_d((BlockPos)mutable)) {
                                final BlockPos distance = new BlockPos(Math.abs(mutable.func_177958_n() - center.func_177958_n()), 0, Math.abs(mutable.func_177952_p() - center.func_177952_p()));
                                final int diff = 4 - (distance.func_177958_n() + distance.func_177952_p());
                                if (diff >= 0) {
                                    IBlockState up = null;
                                    if (diff == 0) {
                                        if (distance.func_177958_n() == distance.func_177952_p()) {
                                            up = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.ANCIENT_PILLAR);
                                        }
                                        else {
                                            if (distance.func_177958_n() <= 0 || distance.func_177952_p() <= 0) {
                                                continue;
                                            }
                                            up = BlocksTC.stoneAncient.func_176223_P();
                                        }
                                    }
                                    else if (diff == 1 && (distance.func_177958_n() == 0 || distance.func_177952_p() == 0)) {
                                        up = BlocksTC.stoneEldritchTile.func_176223_P();
                                    }
                                    else {
                                        up = BlocksTC.stoneAncient.func_176223_P();
                                    }
                                    for (int y = this.field_74887_e.field_78894_e + 1; y < 256; ++y) {
                                        mutable.func_185336_p(y);
                                        if (!this.isReplaceable(world, (BlockPos)mutable)) {
                                            break;
                                        }
                                        this.setWardedBlockState(world, (BlockPos)mutable, up, 2);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                case MAZE: {
                    final int posX = maxX ? (this.field_74887_e.field_78893_d - this.field_74887_e.func_78883_b() / 2) : (this.field_74887_e.field_78897_a + this.field_74887_e.func_78883_b() / 2);
                    final int posZ = maxZ ? (this.field_74887_e.field_78892_f - this.field_74887_e.func_78880_d() / 2) : (this.field_74887_e.field_78896_c + this.field_74887_e.func_78880_d() / 2);
                    final BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(posX, this.field_74887_e.field_78894_e, posZ);
                    final BlockPos center = mutable.func_185334_h();
                    for (int x = structurebb.field_78897_a; x <= structurebb.field_78893_d; ++x) {
                        for (int z = structurebb.field_78896_c; z <= structurebb.field_78892_f; ++z) {
                            mutable.func_181079_c(x, this.field_74887_e.field_78894_e, z);
                            if (!world.func_175623_d((BlockPos)mutable) && this.field_74887_e.func_175898_b((Vec3i)mutable)) {
                                final BlockPos distance = new BlockPos(Math.abs(mutable.func_177958_n() - center.func_177958_n()), 0, Math.abs(mutable.func_177952_p() - center.func_177952_p()));
                                final int diff = 2 - (distance.func_177958_n() + distance.func_177952_p());
                                if (diff >= 0) {
                                    IBlockState up = null;
                                    if (diff == 0) {
                                        if (distance.func_177958_n() == 0 || distance.func_177952_p() == 0) {
                                            up = BlocksTC.stoneEldritchTile.func_176223_P();
                                        }
                                        else {
                                            up = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.ANCIENT_PILLAR);
                                        }
                                    }
                                    else {
                                        up = BlocksTC.stoneAncient.func_176223_P();
                                    }
                                    for (int y = this.field_74887_e.field_78894_e + 1; y < 256; ++y) {
                                        mutable.func_185336_p(y);
                                        if (!this.isReplaceable(world, (BlockPos)mutable)) {
                                            break;
                                        }
                                        this.setWardedBlockState(world, (BlockPos)mutable, up, 2);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                case LIBRARY: {
                    final BlockPos.MutableBlockPos mutable2 = new BlockPos.MutableBlockPos();
                    final Vec3d center2 = new Vec3d(maxX ? (this.field_74887_e.field_78893_d - this.field_74887_e.func_78883_b() / 2.0) : (this.field_74887_e.field_78897_a + this.field_74887_e.func_78883_b() / 2.0), (double)this.field_74887_e.field_78894_e, maxZ ? (this.field_74887_e.field_78892_f - this.field_74887_e.func_78880_d() / 2.0) : (this.field_74887_e.field_78896_c + this.field_74887_e.func_78880_d() / 2.0));
                    for (int x2 = structurebb.field_78897_a; x2 <= structurebb.field_78893_d; ++x2) {
                        for (int z2 = structurebb.field_78896_c; z2 <= structurebb.field_78892_f; ++z2) {
                            mutable2.func_181079_c(x2, this.field_74887_e.field_78894_e, z2);
                            if (!world.func_175623_d((BlockPos)mutable2) && this.field_74887_e.func_175898_b((Vec3i)mutable2)) {
                                final BlockPos distance2 = new BlockPos(Math.abs(mutable2.func_177958_n() - center2.field_72450_a), 0.0, Math.abs(mutable2.func_177952_p() - center2.field_72449_c));
                                final int diff2 = 2 - (distance2.func_177958_n() + distance2.func_177952_p());
                                if (diff2 >= 0) {
                                    IBlockState up2 = null;
                                    if (diff2 == 0) {
                                        if (distance2.func_177958_n() == 0 || distance2.func_177952_p() == 0) {
                                            up2 = BlocksTC.stoneEldritchTile.func_176223_P();
                                        }
                                        else {
                                            up2 = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.ANCIENT_PILLAR);
                                        }
                                    }
                                    else {
                                        up2 = BlocksTC.stoneAncient.func_176223_P();
                                    }
                                    for (int y2 = this.field_74887_e.field_78894_e + 1; y2 < 256; ++y2) {
                                        mutable2.func_185336_p(y2);
                                        if (!this.isReplaceable(world, (BlockPos)mutable2)) {
                                            break;
                                        }
                                        this.setWardedBlockState(world, (BlockPos)mutable2, up2, 2);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
            }
        }
    }
    
    @Override
    protected void func_143012_a(final NBTTagCompound tag) {
        super.func_143012_a(tag);
        tag.func_74768_a("pt", this.type.getID());
    }
    
    @Override
    protected void func_143011_b(final NBTTagCompound tag, final TemplateManager templateManager) {
        super.func_143011_b(tag, templateManager);
        this.type = PillarType.fromID(tag.func_74762_e("pt"));
    }
    
    public enum PillarType
    {
        GENERIC(0), 
        MAZE(1), 
        LIBRARY(2);
        
        private final int id;
        
        private PillarType(final int i) {
            this.id = i;
        }
        
        public int getID() {
            return this.id;
        }
        
        @Nullable
        public static PillarType fromID(final int id) {
            for (final PillarType t : values()) {
                if (t.getID() == id) {
                    return t;
                }
            }
            return null;
        }
    }
}
