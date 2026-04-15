// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.models;

import binnie.extratrees.wood.WoodManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.extratrees.blocks.decor.FenceType;
import net.minecraft.util.math.AxisAlignedBB;
import binnie.core.models.ModelManager;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import forestry.api.core.IModelBaker;
import binnie.core.models.AABBModelBaker;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockFence;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.item.ItemStack;
import binnie.extratrees.blocks.decor.BlockMultiFence;
import forestry.core.models.ModelBlockCached;

public class ModelMultiFence extends ModelBlockCached<BlockMultiFence, Key>
{
    public static final float POST_WIDGTH = 0.25f;
    public static final float POST_HEIGHT = 1.0f;
    public static final float SCALE = 0.0625f;
    
    public ModelMultiFence() {
        super((Class)BlockMultiFence.class);
    }
    
    protected Key getInventoryKey(final ItemStack stack) {
        return new Key(TileEntityMetadata.getItemDamage(stack), false, false, false, false);
    }
    
    protected Key getWorldKey(final IBlockState state) {
        final IExtendedBlockState stateExtended = (IExtendedBlockState)state;
        final IBlockAccess world = (IBlockAccess)stateExtended.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
        final BlockPos pos = (BlockPos)stateExtended.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        final int meta = TileEntityMetadata.getTileMetadata(world, pos);
        return new Key(meta, (boolean)state.func_177229_b((IProperty)BlockFence.field_176528_N), (boolean)state.func_177229_b((IProperty)BlockFence.field_176525_b), (boolean)state.func_177229_b((IProperty)BlockFence.field_176526_a), (boolean)state.func_177229_b((IProperty)BlockFence.field_176527_M));
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final Key key, final BlockMultiFence block) {
        if (key == null) {
            return null;
        }
        final AABBModelBaker baker = new AABBModelBaker();
        this.bakeBlock(block, key, (IModelBaker)baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
    
    protected IBakedModel bakeModel(final ItemStack stack, final World world, final Key key) {
        if (key == null) {
            return null;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (!this.blockClass.isInstance(block)) {
            return null;
        }
        final BlockMultiFence bBlock = this.blockClass.cast(block);
        final IModelBaker baker = (IModelBaker)new AABBModelBaker();
        this.bakeBlock(bBlock, key, baker, true);
        baker.setModelState(ModelManager.getDefaultFenceState());
        return (IBakedModel)(this.itemModel = baker.bakeModel(true));
    }
    
    protected void bakeBlock(final BlockMultiFence block, final Key key, final IModelBaker baker, final boolean inventory) {
        final AABBModelBaker modelBaker = (AABBModelBaker)baker;
        if (inventory) {
            this.bakeItemModel(block, modelBaker, key);
        }
        else {
            this.bakeBlockModel(block, modelBaker, key);
        }
    }
    
    private void bakeItemModel(final BlockMultiFence block, final AABBModelBaker modelBaker, final Key key) {
        final int meta = key.meta;
        final FenceType type = key.type;
        for (int i = 0; i < 5; ++i) {
            final float thickness = 0.125f;
            boolean secondary = false;
            final boolean bottomBar = !type.isSolid();
            float topBarMaxY = 0.9375f;
            float topBarMinY = 0.8125f;
            float bottomBarMaxY = 0.4375f;
            float bottomBarMinY = 0.3125f;
            if (type.getSize() == 2) {
                bottomBarMinY -= 0.25f;
                bottomBarMaxY -= 0.25f;
                topBarMinY -= 0.25f;
                topBarMaxY -= 0.25f;
            }
            if (type.getSize() == 1) {
                bottomBarMinY -= 0.25f;
                bottomBarMaxY -= 0.25f;
            }
            if (type.isSolid()) {
                topBarMinY = bottomBarMinY;
            }
            float minX = 0.4375f;
            float maxX = 0.5625f;
            float minZ = -0.125f;
            float maxZ = 1.125f;
            if (i == 0) {
                modelBaker.setModelBounds(new AxisAlignedBB(0.375, 0.0, 0.0, 0.625, 1.0, 0.25));
            }
            else if (i == 1) {
                modelBaker.setModelBounds(new AxisAlignedBB(0.375, 0.0, 0.75, 0.625, 1.0, 1.0));
            }
            else if (i == 2) {
                modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)topBarMinY, (double)minZ, (double)maxX, (double)topBarMaxY, (double)maxZ));
                secondary = true;
            }
            else if (i == 3) {
                if (!bottomBar) {
                    continue;
                }
                modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)bottomBarMinY, (double)minZ, (double)maxX, (double)bottomBarMaxY, (double)maxZ));
                secondary = true;
            }
            else if (i == 4) {
                if (type.isEmbossed()) {
                    minX -= 0.05625f;
                    maxX += 0.05625f;
                    minZ -= 0.0625f;
                    maxZ += 0.0625f;
                    float minY = 0.0f;
                    float maxY = 1.0f;
                    if (type.getSize() != 1 && !type.isSolid()) {
                        minY = bottomBarMinY + 0.1875f;
                        maxY = topBarMaxY - 0.1875f;
                    }
                    else if (type.getSize() == 1 && type.isSolid()) {
                        minY = bottomBarMinY + 0.1875f;
                        maxY = topBarMaxY - 0.1875f;
                    }
                    else {
                        minY = 0.3125f;
                        maxY = 0.6875f;
                    }
                    if (type.isSolid() && type.getSize() == 0) {
                        minY -= 0.0625f;
                        maxY -= 0.0625f;
                    }
                    if (type.isSolid() && type.getSize() == 2) {
                        minY += 0.0625f;
                        maxY += 0.0625f;
                    }
                    modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ));
                }
                else {
                    if (type.getSize() != 1) {
                        continue;
                    }
                    if (type.isSolid()) {
                        continue;
                    }
                    modelBaker.setModelBounds(new AxisAlignedBB((double)minX, 0.4375, (double)minZ, (double)maxX, 0.5625, (double)maxZ));
                    secondary = true;
                }
            }
            modelBaker.addBlockModel(null, block.getSprite(meta, secondary), 0);
        }
    }
    
    private void bakeBlockModel(final BlockMultiFence block, final AABBModelBaker modelBaker, final Key key) {
        float minPostPos = 0.375f;
        float maxPostPos = 0.625f;
        final int meta = key.meta;
        final FenceType fenceType = key.type;
        final TextureAtlasSprite primarySprite = block.getSprite(meta, false);
        final TextureAtlasSprite secondarySprite = block.getSprite(meta, true);
        modelBaker.setModelBounds(new AxisAlignedBB((double)minPostPos, 0.0, (double)minPostPos, (double)maxPostPos, 1.0, (double)maxPostPos));
        modelBaker.addBlockModel(null, primarySprite, 0);
        final boolean connectNegX = key.west;
        final boolean connectPosX = key.east;
        final boolean connectNegZ = key.north;
        final boolean connectPosZ = key.south;
        boolean connectAnyX = connectNegX || connectPosX;
        final boolean connectAnyZ = connectNegZ || connectPosZ;
        if (!connectAnyX && !connectAnyZ) {
            connectAnyX = true;
        }
        minPostPos = 0.4375f;
        maxPostPos = 0.5625f;
        float barMinY = 0.75f;
        float barMaxY = 0.9375f;
        final float minX = connectNegX ? 0.0f : minPostPos;
        final float maxX = connectPosX ? 1.0f : maxPostPos;
        final float minZ = connectNegZ ? 0.0f : minPostPos;
        final float maxZ = connectPosZ ? 1.0f : maxPostPos;
        boolean renderBottom = true;
        if (fenceType.getSize() == 2) {
            barMaxY -= 0.3125f;
            barMinY -= 0.3125f;
        }
        if (fenceType.isSolid()) {
            renderBottom = false;
            if (fenceType.getSize() == 0) {
                barMinY = 0.375f;
            }
            else {
                barMinY = 0.0625f;
            }
        }
        final float totalMaxY = barMaxY;
        if (connectAnyX) {
            modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)barMinY, (double)minPostPos, (double)maxX, (double)barMaxY, (double)maxPostPos));
            modelBaker.addBlockModel(null, secondarySprite, 0);
        }
        if (connectAnyZ) {
            modelBaker.setModelBounds(new AxisAlignedBB((double)minPostPos, (double)barMinY, (double)minZ, (double)maxPostPos, (double)barMaxY, (double)maxZ));
            modelBaker.addBlockModel(null, secondarySprite, 0);
        }
        if (renderBottom) {
            barMinY -= 0.375f;
            barMaxY -= 0.375f;
            if (fenceType.getSize() == 1) {
                barMinY += 0.0625f;
            }
            if (connectAnyX) {
                modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)barMinY, (double)minPostPos, (double)maxX, (double)barMaxY, (double)maxPostPos));
                modelBaker.addBlockModel(null, secondarySprite, 0);
            }
            if (connectAnyZ) {
                modelBaker.setModelBounds(new AxisAlignedBB((double)minPostPos, (double)barMinY, (double)minZ, (double)maxPostPos, (double)barMaxY, (double)maxZ));
                modelBaker.addBlockModel(null, secondarySprite, 0);
            }
            if (fenceType.getSize() == 1) {
                barMinY -= 0.375f;
                barMaxY -= 0.375f;
                barMaxY += 0.0625f;
                if (connectAnyX) {
                    modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)barMinY, (double)minPostPos, (double)maxX, (double)barMaxY, (double)maxPostPos));
                    modelBaker.addBlockModel(null, secondarySprite, 0);
                }
                if (connectAnyZ) {
                    modelBaker.setModelBounds(new AxisAlignedBB((double)minPostPos, (double)barMinY, (double)minZ, (double)maxPostPos, (double)barMaxY, (double)maxZ));
                    modelBaker.addBlockModel(null, secondarySprite, 0);
                }
            }
        }
        final float totalMinY = barMinY;
        if (fenceType.isEmbossed()) {
            minPostPos -= 0.046875f;
            maxPostPos += 0.046875f;
            float minY = totalMinY + 0.125f;
            float maxY = totalMaxY - 0.125f;
            if (fenceType.getSize() == 1 && !fenceType.isSolid()) {
                minY = 0.375f;
                maxY = 0.625f;
            }
            else if (fenceType.getSize() == 0 && fenceType.isSolid()) {
                minY -= 0.25f;
                maxY -= 0.25f;
            }
            else if (fenceType.getSize() == 2 && fenceType.isSolid()) {
                minY += 0.25f;
                maxY += 0.25f;
            }
            if (connectAnyX) {
                modelBaker.setModelBounds(new AxisAlignedBB((double)minX, (double)minY, (double)minPostPos, (double)maxX, (double)maxY, (double)maxPostPos));
                modelBaker.addBlockModel(null, primarySprite, 0);
            }
            if (connectAnyZ) {
                modelBaker.setModelBounds(new AxisAlignedBB((double)minPostPos, (double)minY, (double)minZ, (double)maxPostPos, (double)maxY, (double)maxZ));
                modelBaker.addBlockModel(null, primarySprite, 0);
            }
        }
        modelBaker.setParticleSprite(primarySprite);
    }
    
    public static class Key
    {
        private final boolean west;
        private final boolean east;
        private final boolean north;
        private final boolean south;
        private final int meta;
        private final FenceType type;
        
        public Key(final int meta, final boolean west, final boolean east, final boolean north, final boolean south) {
            this.meta = meta;
            this.type = WoodManager.getFenceType(meta);
            this.west = west;
            this.east = east;
            this.south = south;
            this.north = north;
        }
        
        @Override
        public int hashCode() {
            return Integer.hashCode(this.meta) + Boolean.hashCode(this.east) + Boolean.hashCode(this.west) + Boolean.hashCode(this.south) + Boolean.hashCode(this.north);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            final Key key = (Key)obj;
            return key.meta == this.meta && this.west == key.west && this.south == key.south && this.north == key.north && this.east == key.east;
        }
    }
}
