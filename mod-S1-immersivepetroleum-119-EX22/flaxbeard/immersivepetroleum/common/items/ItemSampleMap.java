// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.items;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.material.MapColor;
import com.google.common.collect.Multiset;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.HashMultiset;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraft.world.storage.MapData;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.item.ItemMap;

public class ItemSampleMap extends ItemMap
{
    public static ItemStack setupNewMap(final World worldIn, final double worldX, final double worldZ, final byte scale, final boolean trackingPosition, final boolean unlimitedTracking) {
        final ItemStack itemstack = new ItemStack(IPContent.itemProjector, 1, worldIn.func_72841_b("map"));
        final String s = "map_" + itemstack.func_77960_j();
        final MapData mapdata = new MapData(s);
        worldIn.func_72823_a(s, (WorldSavedData)mapdata);
        mapdata.func_176054_a(worldX, worldZ, (int)(mapdata.field_76197_d = scale));
        mapdata.field_76200_c = worldIn.field_73011_w.getDimension();
        mapdata.field_186210_e = trackingPosition;
        mapdata.field_191096_f = unlimitedTracking;
        mapdata.func_76185_a();
        return itemstack;
    }
    
    public ItemSampleMap(final String name) {
        this.func_77655_b("immersivepetroleum." + name);
        IPContent.registeredIPItems.add((Item)this);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
    }
    
    public void func_77872_a(final World worldIn, final Entity viewer, final MapData data) {
        if (worldIn.field_73011_w.getDimension() == data.field_76200_c && viewer instanceof EntityPlayer) {
            final int scaleFactor = 1 << data.field_76197_d;
            final int xCenter = data.field_76201_a;
            final int zCenter = data.field_76199_b;
            final int relPlayerX = MathHelper.func_76128_c(viewer.field_70165_t - xCenter) / scaleFactor + 64;
            final int relPlayerY = MathHelper.func_76128_c(viewer.field_70161_v - zCenter) / scaleFactor + 64;
            int size = 128 / scaleFactor;
            if (worldIn.field_73011_w.func_177495_o()) {
                size /= 2;
            }
            final MapData.MapInfo func_82568_a;
            final MapData.MapInfo mapInfo = func_82568_a = data.func_82568_a((EntityPlayer)viewer);
            ++func_82568_a.field_82569_d;
            boolean flag = false;
            for (int x = relPlayerX - size + 1; x < relPlayerX + size; ++x) {
                if ((x & 0xF) == (mapInfo.field_82569_d & 0xF) || flag) {
                    flag = false;
                    final double d0 = 0.0;
                    for (int y = relPlayerY - size - 1; y < relPlayerY + size; ++y) {
                        if (x >= 0 && y >= -1 && x < 128 && y < 128) {
                            final int relX = x - relPlayerX;
                            final int relY = y - relPlayerY;
                            final boolean flag2 = relX * relX + relY * relY > (size - 2) * (size - 2);
                            final int absX = (xCenter / scaleFactor + x - 64) * scaleFactor;
                            final int absY = (zCenter / scaleFactor + y - 64) * scaleFactor;
                            final Multiset<MapColor> multiset = (Multiset<MapColor>)HashMultiset.create();
                            final Chunk chunk = worldIn.func_175726_f(new BlockPos(absX, 0, absY));
                            if (!chunk.func_76621_g()) {
                                final int chunkCornerX = absX & 0xF;
                                final int chunkCornerY = absY & 0xF;
                                final int k3 = 0;
                                final double d2 = 0.0;
                                if (y >= 0 && relX * relX + relY * relY < size * size && (!flag2 || (x + y & 0x1) != 0x0)) {
                                    final byte b0 = data.field_76198_e[x + y * 128];
                                    final TextureAtlasSprite textureStone = ClientUtils.getSprite(new ResourceLocation("blocks/stone"));
                                    final int[][] texture = textureStone.func_147965_a(0);
                                    final int xIndex = (relX + size) % 5;
                                    final int yIndex = (relY + size) % 256;
                                    if (texture.length != 0 && texture[0].length != 0) {
                                        System.out.println(Integer.toHexString(texture[0][0]));
                                        final byte b2 = (byte)texture[0][0];
                                        if (b0 != b2) {
                                            data.field_76198_e[x + y * 128] = b2;
                                            data.func_176053_a(x, y);
                                            flag = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
