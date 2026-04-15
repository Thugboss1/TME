// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import forestry.core.tiles.TileForestry;

public class MachinePropertiesTesr<T extends TileForestry> extends MachineProperties<T> implements IMachinePropertiesTesr<T>
{
    @Nullable
    @SideOnly(Side.CLIENT)
    private TileEntitySpecialRenderer<? super T> renderer;
    private final String particleTextureLocation;
    private final boolean isFullCube;
    
    public MachinePropertiesTesr(final Class<T> teClass, final String name, final String particleTextureLocation) {
        this(teClass, name, particleTextureLocation, true);
    }
    
    public MachinePropertiesTesr(final Class<T> teClass, final String name, final AxisAlignedBB boundingBox, final String particleTextureLocation) {
        this(teClass, name, boundingBox, particleTextureLocation, true);
    }
    
    public MachinePropertiesTesr(final Class<T> teClass, final String name, final String particleTextureLocation, final boolean isFullCube) {
        super(teClass, name);
        this.particleTextureLocation = particleTextureLocation;
        this.isFullCube = isFullCube;
    }
    
    public MachinePropertiesTesr(final Class<T> teClass, final String name, final AxisAlignedBB boundingBox, final String particleTextureLocation, final boolean isFullCube) {
        super(teClass, name, boundingBox);
        this.particleTextureLocation = particleTextureLocation;
        this.isFullCube = isFullCube;
    }
    
    @SideOnly(Side.CLIENT)
    public void setRenderer(final TileEntitySpecialRenderer<? super T> renderer) {
        this.renderer = renderer;
    }
    
    @Override
    public void registerTileEntity() {
        super.registerTileEntity();
        final Block block = this.getBlock();
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT && this.renderer != null && block != null) {
            ClientRegistry.bindTileEntitySpecialRenderer((Class)this.getTeClass(), (TileEntitySpecialRenderer)this.renderer);
            final Item item = Item.func_150898_a(block);
            if (item != Items.field_190931_a) {
                ForgeHooksClient.registerTESRItemStack(item, 0, (Class)this.getTeClass());
            }
        }
    }
    
    @Override
    public String getParticleTextureLocation() {
        return this.particleTextureLocation;
    }
    
    @Override
    public boolean isFullCube(final IBlockState state) {
        return this.isFullCube;
    }
}
