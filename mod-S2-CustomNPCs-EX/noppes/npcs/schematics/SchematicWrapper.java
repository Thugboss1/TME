// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.schematics;

import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.IProperty;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.util.math.Vec3i;
import net.minecraft.init.Blocks;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.ChunkPos;
import java.util.Map;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class SchematicWrapper
{
    public static final int buildSize = 10000;
    private BlockPos offset;
    private BlockPos start;
    public ISchematic schema;
    public int buildPos;
    public int size;
    public int rotation;
    private World world;
    public boolean isBuilding;
    public boolean firstLayer;
    private Map<ChunkPos, NBTTagCompound>[] tileEntities;
    
    public SchematicWrapper(final ISchematic schematic) {
        this.offset = BlockPos.field_177992_a;
        this.start = BlockPos.field_177992_a;
        this.rotation = 0;
        this.isBuilding = false;
        this.firstLayer = true;
        this.schema = schematic;
        this.size = schematic.getWidth() * schematic.getHeight() * schematic.getLength();
        this.tileEntities = new Map[schematic.getHeight()];
        for (int i = 0; i < schematic.getTileEntitySize(); ++i) {
            final NBTTagCompound teTag = schematic.getTileEntity(i);
            final int x = teTag.func_74762_e("x");
            final int y = teTag.func_74762_e("y");
            final int z = teTag.func_74762_e("z");
            Map<ChunkPos, NBTTagCompound> map = this.tileEntities[y];
            if (map == null) {
                map = (this.tileEntities[y] = new HashMap<ChunkPos, NBTTagCompound>());
            }
            map.put(new ChunkPos(x, z), teTag);
        }
    }
    
    public void load(final Schematic s) {
    }
    
    public void init(final BlockPos pos, final World world, final int rotation) {
        this.start = pos;
        this.world = world;
        this.rotation = rotation;
    }
    
    public void offset(final int x, final int y, final int z) {
        this.offset = new BlockPos(x, y, z);
    }
    
    public void build() {
        if (this.world == null || !this.isBuilding) {
            return;
        }
        long endPos = this.buildPos + 10000;
        if (endPos > this.size) {
            endPos = this.size;
        }
        while (this.buildPos < endPos) {
            final int x = this.buildPos % this.schema.getWidth();
            final int z = (this.buildPos - x) / this.schema.getWidth() % this.schema.getLength();
            final int y = ((this.buildPos - x) / this.schema.getWidth() - z) / this.schema.getLength();
            if (this.firstLayer) {
                this.place(x, y, z, 1);
            }
            else {
                this.place(x, y, z, 2);
            }
            ++this.buildPos;
        }
        if (this.buildPos >= this.size) {
            if (this.firstLayer) {
                this.firstLayer = false;
                this.buildPos = 0;
            }
            else {
                this.isBuilding = false;
            }
        }
    }
    
    public void place(final int x, final int y, final int z, final int flag) {
        IBlockState state = this.schema.getBlockState(x, y, z);
        if (state == null || (flag == 1 && !state.func_185913_b() && state.func_177230_c() != Blocks.field_150350_a) || (flag == 2 && (state.func_185913_b() || state.func_177230_c() == Blocks.field_150350_a))) {
            return;
        }
        final int rotation = this.rotation / 90;
        final BlockPos pos = this.start.func_177971_a((Vec3i)this.rotatePos(x, y, z, rotation));
        state = this.rotationState(state, rotation);
        this.world.func_180501_a(pos, state, 2);
        if (state.func_177230_c() instanceof ITileEntityProvider) {
            final TileEntity tile = this.world.func_175625_s(pos);
            if (tile != null) {
                final NBTTagCompound comp = this.getTileEntity(x, y, z, pos);
                if (comp != null) {
                    tile.func_145839_a(comp);
                }
            }
        }
    }
    
    public IBlockState rotationState(final IBlockState state, final int rotation) {
        if (rotation == 0) {
            return state;
        }
        final Set<IProperty<?>> set = (Set<IProperty<?>>)state.func_177228_b().keySet();
        for (final IProperty prop : set) {
            if (!(prop instanceof PropertyDirection)) {
                continue;
            }
            EnumFacing direction = (EnumFacing)state.func_177229_b(prop);
            if (direction == EnumFacing.UP) {
                continue;
            }
            if (direction == EnumFacing.DOWN) {
                continue;
            }
            for (int i = 0; i < rotation; ++i) {
                direction = direction.func_176746_e();
            }
            return state.func_177226_a(prop, (Comparable)direction);
        }
        return state;
    }
    
    public NBTTagCompound getTileEntity(final int x, final int y, final int z, final BlockPos pos) {
        if (y >= this.tileEntities.length || this.tileEntities[y] == null) {
            return null;
        }
        NBTTagCompound compound = this.tileEntities[y].get(new ChunkPos(x, z));
        if (compound == null) {
            return null;
        }
        compound = compound.func_74737_b();
        compound.func_74768_a("x", pos.func_177958_n());
        compound.func_74768_a("y", pos.func_177956_o());
        compound.func_74768_a("z", pos.func_177952_p());
        return compound;
    }
    
    public NBTTagCompound getNBTSmall() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74777_a("Width", this.schema.getWidth());
        compound.func_74777_a("Height", this.schema.getHeight());
        compound.func_74777_a("Length", this.schema.getLength());
        compound.func_74778_a("SchematicName", this.schema.getName());
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.size && i < 25000; ++i) {
            final IBlockState state = this.schema.getBlockState(i);
            if (state.func_177230_c() == Blocks.field_150350_a || state.func_177230_c() == Blocks.field_189881_dj) {
                list.func_74742_a((NBTBase)new NBTTagCompound());
            }
            else {
                list.func_74742_a((NBTBase)NBTUtil.func_190009_a(new NBTTagCompound(), this.schema.getBlockState(i)));
            }
        }
        compound.func_74782_a("Data", (NBTBase)list);
        return compound;
    }
    
    public BlockPos rotatePos(final int x, final int y, final int z, final int rotation) {
        if (rotation == 1) {
            return new BlockPos(this.schema.getLength() - z - 1, y, x);
        }
        if (rotation == 2) {
            return new BlockPos(this.schema.getWidth() - x - 1, y, this.schema.getLength() - z - 1);
        }
        if (rotation == 3) {
            return new BlockPos(z, y, this.schema.getWidth() - x - 1);
        }
        return new BlockPos(x, y, z);
    }
    
    public int getPercentage() {
        final double l = this.buildPos + (this.firstLayer ? 0 : this.size);
        return (int)(l / this.size * 50.0);
    }
}
