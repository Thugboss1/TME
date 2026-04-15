// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.ScaledResolution;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.world.Teleporter;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import com.rwtema.extrautils2.dimensions.TeleporterBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Map;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import java.util.Locale;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.dimensions.DimensionEntry;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.tile.TileTeleporter;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.Entity;
import java.util.WeakHashMap;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;
import net.minecraft.block.properties.PropertyBool;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockTeleporter extends XUBlockStatic
{
    public static final PropertyEnumSimple<Type> property_type;
    public static final PropertyBool property_unbreakable;
    public static EnumMap<Side, WeakHashMap<Entity, TeleportingEntityEntry>> teleportingEntities;
    
    public BlockTeleporter() {
        MinecraftForge.EVENT_BUS.register((Object)EventHandler.class);
    }
    
    public static boolean isValid(final Entity entityIn) {
        return !entityIn.func_184218_aH() && !entityIn.func_184207_aI() && entityIn.func_184222_aU() && !entityIn.field_70128_L && entityIn instanceof EntityPlayer;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addDropProperties((IProperty)BlockTeleporter.property_type).addWorldProperties((IProperty)BlockTeleporter.property_unbreakable).build();
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        if (blockState.func_177229_b((IProperty)BlockTeleporter.property_unbreakable)) {
            return -1.0f;
        }
        return super.func_176195_g(blockState, worldIn, pos);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        worldIn.func_175656_a(pos.func_177984_a(), BlockStates.TORCH_UP);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTeleporter();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final Type value = (Type)state.func_177229_b((IProperty)BlockTeleporter.property_type);
        return BoxModel.newStandardBlock(value.tex);
    }
    
    public void func_176199_a(final World worldIn, final BlockPos pos, final Entity entityIn) {
        if (isValid(entityIn)) {
            final IBlockState state = worldIn.func_180495_p(pos);
            if (state.func_177230_c() == this) {
                final Type type = (Type)state.func_177229_b((IProperty)BlockTeleporter.property_type);
                if (type.dimension != null || worldIn.field_73011_w.getDimension() != 0) {
                    BlockTeleporter.teleportingEntities.computeIfAbsent(worldIn.field_72995_K ? Side.CLIENT : Side.SERVER, p -> new WeakHashMap()).putIfAbsent(entityIn, new TeleportingEntityEntry(type, pos));
                }
            }
        }
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
    }
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
        for (int i = 0; i < this.xuBlockState.dropmeta2state.length; ++i) {
            if (!((Type)this.xuBlockState.dropmeta2state[i].func_177229_b((IProperty)BlockTeleporter.property_type)).debug || ExtraUtils2.deobf) {
                list.add(new ItemStack(itemIn, 1, i));
            }
        }
    }
    
    static {
        property_type = new PropertyEnumSimple<Type>(Type.class);
        property_unbreakable = PropertyBool.func_177716_a("unbreakable");
        BlockTeleporter.teleportingEntities = new EnumMap<Side, WeakHashMap<Entity, TeleportingEntityEntry>>(Side.class);
    }
    
    public enum Type
    {
        OVERWORLD((DimensionEntry)null, false), 
        DEEP_DARK(XU2Entries.deep_dark, false), 
        SPECIAL_DIM(XU2Entries.specialdim, true);
        
        @Nullable
        public final DimensionEntry dimension;
        public final String tex;
        public final boolean debug;
        
        private Type(final DimensionEntry dimension, final boolean debug) {
            this.dimension = dimension;
            this.debug = debug;
            this.tex = this.name().toLowerCase(Locale.ENGLISH) + "_portal";
        }
        
        public int getDestinationID() {
            if (this.dimension == null) {
                return 0;
            }
            return this.dimension.id;
        }
    }
    
    public static class TeleportingEntityEntry
    {
        @Nonnull
        Type type;
        @Nonnull
        BlockPos pos;
        int time;
        
        public TeleportingEntityEntry(@Nonnull final Type type, @Nonnull final BlockPos pos) {
            this.type = type;
            this.pos = pos;
        }
    }
    
    public static class EventHandler
    {
        @SubscribeEvent
        public static void clientTick(final TickEvent.ClientTickEvent event) {
            if (event.phase == TickEvent.Phase.START) {
                processMap(Side.CLIENT);
            }
        }
        
        @SubscribeEvent
        public static void worldTick(final TickEvent.ServerTickEvent event) {
            if (event.phase == TickEvent.Phase.START) {
                processMap(Side.SERVER);
            }
        }
        
        private static void processMap(final Side side) {
            final WeakHashMap<Entity, TeleportingEntityEntry> map = BlockTeleporter.teleportingEntities.get(side);
            if (map != null) {
                final Iterator<Map.Entry<Entity, TeleportingEntityEntry>> iterator = map.entrySet().iterator();
                while (iterator.hasNext()) {
                    final Map.Entry<Entity, TeleportingEntityEntry> entry = iterator.next();
                    final Entity key = entry.getKey();
                    final TeleportingEntityEntry value = entry.getValue();
                    final World worldObj;
                    if (!BlockTeleporter.isValid(key) || key.field_70128_L || (worldObj = key.field_70170_p) == null || !key.func_174813_aQ().func_72314_b(0.2, 0.2, 0.2).func_72326_a(new AxisAlignedBB(value.pos))) {
                        iterator.remove();
                    }
                    else {
                        final IBlockState state = worldObj.func_180495_p(value.pos);
                        if (state.func_177230_c() != XU2Entries.teleporter.value || state.func_177229_b((IProperty)BlockTeleporter.property_type) != value.type) {
                            iterator.remove();
                        }
                        else {
                            if (key.field_71088_bW > 0) {
                                continue;
                            }
                            final TeleportingEntityEntry teleportingEntityEntry = value;
                            ++teleportingEntityEntry.time;
                            if (worldObj.field_72995_K) {
                                continue;
                            }
                            if (value.time <= 80 + key.func_82145_z()) {
                                continue;
                            }
                            key.field_71088_bW = key.func_82147_ab() + 80;
                            final DimensionEntry dimension = value.type.dimension;
                            int dest = (dimension != null) ? dimension.id : 0;
                            final int curDim = worldObj.field_73011_w.getDimension();
                            if (dest == curDim) {
                                if (curDim == 0) {
                                    iterator.remove();
                                    continue;
                                }
                                dest = 0;
                            }
                            if (key instanceof EntityPlayerMP) {
                                final MinecraftServer mcServer = ((EntityPlayerMP)key).field_71133_b;
                                Teleporter teleporter;
                                if (dest == 0) {
                                    teleporter = new TeleporterBase(mcServer.func_71218_a(0), 0, curDim);
                                }
                                else {
                                    teleporter = dimension.createTeleporter(mcServer.func_71218_a(dest), dest, curDim);
                                }
                                mcServer.func_184103_al().transferPlayerToDimension((EntityPlayerMP)key, dest, teleporter);
                            }
                            iterator.remove();
                        }
                    }
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        @SubscribeEvent
        public static void renderOverlay(final TickEvent.RenderTickEvent event) {
            final Minecraft mc = Minecraft.func_71410_x();
            final WeakHashMap<Entity, TeleportingEntityEntry> map = BlockTeleporter.teleportingEntities.get(Side.CLIENT);
            if (map == null) {
                return;
            }
            final TeleportingEntityEntry entry = map.get(mc.field_71439_g);
            if (entry == null) {
                return;
            }
            GlStateManager.func_179097_i();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            final float v = Math.min((entry.time + MCTimer.renderPartialTickTime) / (80 + mc.field_71439_g.func_82145_z()), 1.0f) * 0.75f;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, v);
            GlStateManager.func_179118_c();
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            final TextureAtlasSprite sprite = Textures.getSprite(entry.type.tex);
            GlStateManager.func_179094_E();
            final ScaledResolution scaledRes = new ScaledResolution(mc);
            final double w = scaledRes.func_78326_a();
            final double h = scaledRes.func_78328_b();
            GlStateManager.func_179137_b(w / 2.0, h / 2.0, 0.0);
            GlStateManager.func_179114_b(MCTimer.renderTimer * 4.0f, 0.0f, 0.0f, 1.0f);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final IVertexBuffer vertexbuffer = IVertexBuffer.getVertexBuffer(tessellator);
            vertexbuffer.begin(7, DefaultVertexFormats.field_181707_g);
            final double s = Math.max(w, h) * 0.71;
            vertexbuffer.pos(-s, s, -90.0).tex(sprite.func_94209_e(), sprite.func_94210_h()).endVertex();
            vertexbuffer.pos(s, s, -90.0).tex(sprite.func_94212_f(), sprite.func_94210_h()).endVertex();
            vertexbuffer.pos(s, -s, -90.0).tex(sprite.func_94212_f(), sprite.func_94206_g()).endVertex();
            vertexbuffer.pos(-s, -s, -90.0).tex(sprite.func_94209_e(), sprite.func_94206_g()).endVertex();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179126_j();
            GlStateManager.func_179141_d();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
}
