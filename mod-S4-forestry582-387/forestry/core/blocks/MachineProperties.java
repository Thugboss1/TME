// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Preconditions;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.utils.MigrationHelper;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.core.utils.BlockUtil;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.core.tiles.TileForestry;

public class MachineProperties<T extends TileForestry> implements IMachineProperties<T>
{
    private final String name;
    private final Class<T> teClass;
    private final AxisAlignedBB boundingBox;
    @Nullable
    private Block block;
    
    public MachineProperties(final Class<T> teClass, final String name) {
        this(teClass, name, new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    public MachineProperties(final Class<T> teClass, final String name, final AxisAlignedBB boundingBox) {
        this.teClass = teClass;
        this.name = name;
        this.boundingBox = boundingBox;
    }
    
    @Override
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    @Nullable
    @Override
    public Block getBlock() {
        return this.block;
    }
    
    @Override
    public AxisAlignedBB getBoundingBox(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return this.boundingBox;
    }
    
    @Nullable
    @Override
    public RayTraceResult collisionRayTrace(final World world, final BlockPos pos, final IBlockState state, final Vec3d startVec, final Vec3d endVec) {
        return BlockUtil.collisionRayTrace(pos, startVec, endVec, this.boundingBox);
    }
    
    @Override
    public void registerTileEntity() {
        TileUtil.registerTile(this.teClass, this.name);
        MigrationHelper.addTileRemappingName(this.name, this.name);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        final ResourceLocation itemNameFromRegistry = item.getRegistryName();
        Preconditions.checkNotNull((Object)itemNameFromRegistry, (Object)"No registry name for item");
        final String identifier = itemNameFromRegistry.func_110623_a();
        manager.registerItemModel(item, 0, identifier);
    }
    
    @Override
    public TileEntity createTileEntity() {
        try {
            return this.teClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Failed to instantiate tile entity of class " + this.teClass.getName(), e);
        }
    }
    
    @Override
    public Class<T> getTeClass() {
        return this.teClass;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    @Override
    public boolean isFullCube(final IBlockState state) {
        return true;
    }
}
