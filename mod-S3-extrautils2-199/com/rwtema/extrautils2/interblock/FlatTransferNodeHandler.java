// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.interblock;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import com.rwtema.extrautils2.utils.datastructures.nbt.NBTSerializer;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessEmptyGlowing;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.RenderHelper;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import com.rwtema.extrautils2.items.ItemFlatTransferNode;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.chunk.Chunk;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import com.rwtema.extrautils2.gui.backend.GuiHandler;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import com.rwtema.extrautils2.entity.chunkdata.EntityChunkData;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.Multimap;
import com.rwtema.extrautils2.entity.chunkdata.ChunkDataModuleManager;

public class FlatTransferNodeHandler extends ChunkDataModuleManager<Multimap<BlockPos, FlatTransferNode>>
{
    public static final FlatTransferNodeHandler INSTANCE;
    public static int[] guiIdSides;
    static Processer<IItemHandler> itemHandlerProcesser;
    static Processer<IFluidHandler> fluidHandlerProcesser;
    
    public void init() {
        for (final EnumFacing facing : EnumFacing.values()) {
            FlatTransferNodeHandler.guiIdSides[facing.ordinal()] = GuiHandler.register("flatTransferNodes_" + facing, (ID, player, world, x, y, z) -> {
                final BlockPos pos = new BlockPos(x, y, z);
                final Multimap flatTransferNodes = EntityChunkData.getChunkData(world.func_175726_f(pos), (ChunkDataModuleManager<Multimap>)this, false);
                flatTransferNodes.get((Object)pos).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final FlatTransferNode flatTransferNode = iterator.next();
                    if (flatTransferNode.side == facing && pos.equals((Object)flatTransferNode.pos)) {
                        return new DynamicContainer() {
                            final /* synthetic */ FlatTransferNode val$flatTransferNode;
                            final /* synthetic */ EntityPlayer val$player;
                            
                            {
                                this.addTitle(Lang.getItemName(this.val$flatTransferNode.getDrop()));
                                this.addWidget(this.val$flatTransferNode.filter.newSlot(76, 13));
                                this.cropAndAddPlayerSlots(this.val$player.field_71071_by);
                                this.validate();
                            }
                            
                            public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
                                return !this.val$flatTransferNode.isDead;
                            }
                        };
                    }
                }
                return null;
            });
        }
    }
    
    @Override
    public Multimap<BlockPos, FlatTransferNode> getCachedBlank() {
        return (Multimap<BlockPos, FlatTransferNode>)ImmutableMultimap.of();
    }
    
    @Override
    public Multimap<BlockPos, FlatTransferNode> createBlank() {
        return (Multimap<BlockPos, FlatTransferNode>)LinkedListMultimap.create();
    }
    
    @Override
    public boolean onUpdate(final Chunk chunk, final Multimap<BlockPos, FlatTransferNode> entries) {
        if (entries.isEmpty()) {
            return true;
        }
        final ArrayList<FlatTransferNode> nodes = new ArrayList<FlatTransferNode>(entries.values());
        Collections.shuffle(nodes);
        final Iterator<FlatTransferNode> iterator = nodes.iterator();
        FlatTransferNode node = null;
        while (iterator.hasNext()) {
            node = iterator.next();
            try {
                if (node.isDead || !node.process(chunk.func_177412_p())) {
                    continue;
                }
                node.dropItemStack(chunk.func_177412_p());
                EntityChunkData.markChunkDirty(chunk);
                node.isDead = true;
            }
            catch (final Exception exception) {
                exception.printStackTrace();
                node.isDead = true;
            }
        }
        entries.values().removeIf(node -> node.isDead);
        return entries.isEmpty();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientTick(final Chunk chunk, final Multimap<BlockPos, FlatTransferNode> data) {
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound base, final Multimap<BlockPos, FlatTransferNode> entries) {
        base.func_74782_a("entries", (NBTBase)NBTHelper.createList(entries.values(), FlatTransferNode::serializeNBT));
    }
    
    @Override
    public Multimap<BlockPos, FlatTransferNode> readFromNBT(final NBTTagCompound tag) {
        final Multimap<BlockPos, FlatTransferNode> multimap = this.createBlank();
        for (final FlatTransferNode node : NBTHelper.processList(tag.func_150295_c("entries", 10), () -> new FlatTransferNode())) {
            multimap.put((Object)node.pos, (Object)node);
        }
        return multimap;
    }
    
    @Override
    public void writeData(final Multimap<BlockPos, FlatTransferNode> data, final XUPacketBuffer buffer) {
        final Collection<FlatTransferNode> values = data.values();
        buffer.writeInt(values.size());
        for (final FlatTransferNode node : values) {
            buffer.writeBlockPos(node.pos);
            buffer.writeByte(node.side.ordinal());
            buffer.writeByte(node.type.ordinal());
            buffer.writeBoolean(node.extract);
        }
    }
    
    @Override
    public void readData(final Multimap<BlockPos, FlatTransferNode> data, final XUPacketBuffer buffer) {
        for (int n = buffer.readInt(), i = 0; i < n; ++i) {
            final BlockPos pos = buffer.readBlockPos();
            final EnumFacing facing = EnumFacing.values()[buffer.readByte()];
            final FlatTransferNode.Type type = FlatTransferNode.Type.values()[buffer.readByte()];
            final boolean extract = buffer.readBoolean();
            data.put((Object)pos, (Object)new FlatTransferNode(pos, facing, type, extract));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void render(final RenderWorldLastEvent event) {
        final WorldClient world = Minecraft.func_71410_x().field_71441_e;
        final List<EntityChunkData> entities = world.func_175644_a((Class)EntityChunkData.class, t -> t != null && t.hasData((ChunkDataModuleManager<Object>)this));
        if (entities.isEmpty()) {
            return;
        }
        final Entity entityIn = Minecraft.func_71410_x().func_175606_aa();
        if (entityIn == null) {
            return;
        }
        FlatTransferNode selectedNode = null;
        if (entityIn instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityIn;
            boolean holding = false;
            for (final ItemStack stack : new ItemStack[] { player.func_184614_ca(), player.func_184592_cb() }) {
                if (StackHelper.isNonNull(stack)) {
                    final Item item = stack.func_77973_b();
                    if (item == XU2Entries.flatTransferNode.value || (XU2Entries.wrench.isActive() && item == XU2Entries.wrench.value)) {
                        holding = true;
                        break;
                    }
                }
            }
            if (holding) {
                selectedNode = ItemFlatTransferNode.getCurrentFlatTransferNode(player);
            }
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer vertexbuffer = IVertexBuffer.getVertexBuffer(tessellator);
        final float partialTicks = event.getPartialTicks();
        final double d0 = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
        final double d2 = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
        final double d3 = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final GLStateAttributes attributes = GLStateAttributes.loadStates();
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179132_a(false);
        Minecraft.func_71410_x().field_71460_t.func_175072_h();
        Minecraft.func_71410_x().field_71460_t.func_180436_i();
        final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
        final MutableModel model = new MutableModel(Transforms.blockTransforms);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        for (final EntityChunkData data : entities) {
            final Multimap<BlockPos, FlatTransferNode> data2 = (Multimap<BlockPos, FlatTransferNode>)data.getData((ChunkDataModuleManager<Multimap>)this);
            for (final FlatTransferNode node : data2.values()) {
                final boolean isSelected = selectedNode == node;
                IBlockAccess access;
                if (isSelected) {
                    GlStateManager.func_179097_i();
                    Minecraft.func_71410_x().field_71460_t.func_175072_h();
                    access = (IBlockAccess)BlockAccessEmptyGlowing.INSTANCE;
                }
                else {
                    access = (IBlockAccess)world;
                }
                final int i = access.func_175626_b(node.pos, 0);
                final int j = i % 65536;
                final int k = i / 65536;
                OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
                final EnumFacing texDirection = node.extract ? EnumFacing.UP : EnumFacing.DOWN;
                vertexbuffer.begin(7, DefaultVertexFormats.field_176600_a);
                vertexbuffer.setTranslation(-d0, -d2, -d3);
                final BoxModel boxes = new BoxModel();
                boxes.addBox(0.0f, -9.765625E-4f, 0.0f, 1.0f, 9.765625E-4f, 1.0f, (node.type == FlatTransferNode.Type.ITEM) ? "transfernodes/flat_transfernode_items" : "transfernodes/flat_transfernode_fluids").setTextureSides(texDirection, "transfernodes/flat_transfernode_back");
                if (isSelected) {
                    Box box = boxes.addBox(0.0f, -9.765625E-4f, 0.0f, 1.0f, 9.765625E-4f, 1.0f, "transfernodes/flat_transfernode_selection");
                    box.setInvisible(texDirection);
                    box.color = -16711936;
                    box = boxes.addBox(0.0f, -9.765625E-4f, 0.0f, 1.0f, 9.765625E-4f, 1.0f, "transfernodes/flat_transfernode_selection");
                    box.setInvisible(texDirection.func_176734_d());
                    box.color = -16776961;
                }
                boxes.rotateToSide(node.side);
                boxes.loadIntoMutable(model, null);
                dispatcher.func_175019_b().func_178267_a(access, (IBakedModel)model, Blocks.field_150350_a.func_176223_P(), node.pos, CompatClientHelper.unwrap(vertexbuffer), false);
                tessellator.func_78381_a();
                vertexbuffer.setTranslation(0.0, 0.0, 0.0);
                if (isSelected) {
                    Minecraft.func_71410_x().field_71460_t.func_180436_i();
                    GlStateManager.func_179126_j();
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        }
        Minecraft.func_71410_x().field_71460_t.func_175072_h();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179103_j(7424);
        attributes.restore();
    }
    
    static {
        INSTANCE = new FlatTransferNodeHandler();
        FlatTransferNodeHandler.guiIdSides = new int[6];
        FlatTransferNodeHandler.itemHandlerProcesser = new Processer<IItemHandler>(CapGetter.ItemHandler) {
            @Override
            public void transfer(final World world, final TileEntity input, final TileEntity output, final IItemHandler inputCap, final IItemHandler outputCap, final SingleStackHandlerFilter.EitherFilter filter) {
                for (int i = 0; i < inputCap.getSlots(); ++i) {
                    ItemStack extractItem = inputCap.extractItem(i, 1, true);
                    if (StackHelper.isNonNull(extractItem)) {
                        if (filter.matches(extractItem)) {
                            ItemStack insert = InventoryHelper.insert(outputCap, extractItem, true);
                            if (!StackHelper.isNonNull(insert)) {
                                extractItem = inputCap.extractItem(i, 1, false);
                                if (!StackHelper.isNull(extractItem)) {
                                    insert = InventoryHelper.insert(outputCap, extractItem, false);
                                    if (StackHelper.isNonNull(insert)) {
                                        insert = inputCap.insertItem(i, insert, false);
                                        if (StackHelper.isNonNull(insert)) {
                                            final BlockPos pos = input.func_174877_v();
                                            InventoryHelper.dropItemStack(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), insert);
                                        }
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        };
        FlatTransferNodeHandler.fluidHandlerProcesser = new Processer<IFluidHandler>(CapGetter.FluidHandler) {
            @Override
            public void transfer(final World world, final TileEntity input, final TileEntity output, final IFluidHandler inputCap, final IFluidHandler outputCap, final SingleStackHandlerFilter.EitherFilter filter) {
                FluidStack drain;
                if (filter.hasFilter()) {
                    drain = null;
                    for (final IFluidTankProperties properties : inputCap.getTankProperties()) {
                        if (properties.canDrain()) {
                            final FluidStack contents = properties.getContents();
                            if (contents != null && contents.amount > 0 && filter.matches(contents)) {
                                final FluidStack copy = contents.copy();
                                copy.amount = 200;
                                drain = inputCap.drain(copy, false);
                            }
                        }
                    }
                }
                else {
                    drain = inputCap.drain(200, false);
                }
                if (drain != null && drain.amount > 0) {
                    final int amount = outputCap.fill(drain, false);
                    if (amount > 0) {
                        outputCap.fill(inputCap.drain(amount, true), true);
                    }
                }
            }
        };
        MinecraftForge.EVENT_BUS.register((Object)FlatTransferNodeHandler.INSTANCE);
    }
    
    public static class FlatTransferNode implements INBTSerializable<NBTTagCompound>
    {
        static NBTSerializer<FlatTransferNode> serializer;
        public BlockPos pos;
        public EnumFacing side;
        public boolean extract;
        public SingleStackHandlerFilter.EitherFilter filter;
        public Type type;
        public boolean isDead;
        @Nullable
        AxisAlignedBB bb;
        
        private FlatTransferNode() {
            this.filter = new SingleStackHandlerFilter.EitherFilter();
        }
        
        public FlatTransferNode(final BlockPos pos, final EnumFacing side, final Type type, final boolean extract) {
            this.filter = new SingleStackHandlerFilter.EitherFilter();
            this.pos = pos;
            this.side = side;
            this.type = type;
            this.extract = extract;
        }
        
        public void dropItemStack(final World world) {
            InventoryHelper.dropItemStackAtPosition(world, this.getDrop(), this.pos.func_177958_n() + 0.5 * (1 + this.side.func_82601_c()), this.pos.func_177956_o() + 0.5 * (1 + this.side.func_96559_d()), this.pos.func_177952_p() + 0.5 * (1 + this.side.func_82599_e()));
            final ItemStack filterStack = this.filter.getStack();
            if (StackHelper.isNonNull(filterStack)) {
                InventoryHelper.dropItemStackAtPosition(world, filterStack, this.pos.func_177958_n() + 0.5 * (1 + this.side.func_82601_c()), this.pos.func_177956_o() + 0.5 * (1 + this.side.func_96559_d()), this.pos.func_177952_p() + 0.5 * (1 + this.side.func_82599_e()));
            }
        }
        
        public AxisAlignedBB getBounds() {
            if (this.bb == null) {
                float x0 = 0.0f;
                float x2 = 1.0f;
                float y0 = 0.0f;
                float y2 = 1.0f;
                float z0 = 0.0f;
                float z2 = 1.0f;
                switch (this.side) {
                    case DOWN: {
                        y2 = 0.0f;
                        break;
                    }
                    case UP: {
                        y0 = 1.0f;
                        break;
                    }
                    case NORTH: {
                        z2 = 0.0f;
                        break;
                    }
                    case SOUTH: {
                        z0 = 1.0f;
                        break;
                    }
                    case WEST: {
                        x2 = 0.0f;
                        break;
                    }
                    case EAST: {
                        x0 = 1.0f;
                        break;
                    }
                }
                x0 += this.pos.func_177958_n();
                x2 += this.pos.func_177958_n();
                y0 += this.pos.func_177956_o();
                y2 += this.pos.func_177956_o();
                z0 += this.pos.func_177952_p();
                z2 += this.pos.func_177952_p();
                this.bb = new AxisAlignedBB((double)x0, (double)y0, (double)z0, (double)x2, (double)y2, (double)z2);
            }
            return this.bb;
        }
        
        public NBTTagCompound serializeNBT() {
            return FlatTransferNode.serializer.serialize(this);
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            FlatTransferNode.serializer.deserialize(this, nbt);
        }
        
        public boolean process(final World world) {
            final long totalWorldTime = world.func_82737_E();
            if (totalWorldTime % 4L != 0L) {
                return false;
            }
            final TileEntity owner = world.func_175625_s(this.pos);
            if (owner == null) {
                return true;
            }
            if (totalWorldTime % 10L != 0L) {
                return false;
            }
            final TileEntity neighbour = world.func_175625_s(this.pos.func_177972_a(this.side));
            if (neighbour == null) {
                return false;
            }
            TileEntity input;
            TileEntity output;
            EnumFacing dir;
            if (this.extract) {
                input = owner;
                output = neighbour;
                dir = this.side;
            }
            else {
                input = neighbour;
                output = owner;
                dir = this.side.func_176734_d();
            }
            switch (this.type) {
                case ITEM: {
                    FlatTransferNodeHandler.itemHandlerProcesser.process(world, input, output, dir, this.filter);
                    break;
                }
                case FLUIDS: {
                    FlatTransferNodeHandler.fluidHandlerProcesser.process(world, input, output, dir, this.filter);
                    break;
                }
            }
            return false;
        }
        
        public ItemStack getDrop() {
            return XU2Entries.flatTransferNode.newStack(1, this.type.ordinal());
        }
        
        static {
            FlatTransferNode.serializer = new NBTSerializer<FlatTransferNode>(null).registerBlockPos("pos", t -> t.pos, (t, e) -> t.pos = e).registerEnum("side", EnumFacing.class, t -> t.side, (t, e) -> t.side = e).registerEnum("type", Type.class, t -> t.type, (t, e) -> t.type = e).registerNBTSerializable("filter", t -> t.filter).registerBoolean("extract", t -> t.extract, (t, e) -> t.extract = e);
        }
        
        public enum Type
        {
            ITEM, 
            FLUIDS;
        }
    }
    
    public abstract static class Processer<T>
    {
        final CapGetter<T> capGetter;
        
        public Processer(final CapGetter<T> capGetter) {
            this.capGetter = capGetter;
        }
        
        public void process(final World world, final TileEntity input, final TileEntity output, final EnumFacing direction, final SingleStackHandlerFilter.EitherFilter filter) {
            if (!this.capGetter.hasInterface((ICapabilityProvider)input, direction) || !this.capGetter.hasInterface((ICapabilityProvider)output, direction.func_176734_d())) {
                return;
            }
            final T inputCap = this.capGetter.getInterface((ICapabilityProvider)input, direction);
            final T outputCap = this.capGetter.getInterface((ICapabilityProvider)output, direction.func_176734_d());
            if (inputCap == outputCap || inputCap.equals(outputCap)) {
                return;
            }
            this.transfer(world, input, output, inputCap, outputCap, filter);
        }
        
        public abstract void transfer(final World p0, final TileEntity p1, final TileEntity p2, final T p3, final T p4, final SingleStackHandlerFilter.EitherFilter p5);
    }
}
