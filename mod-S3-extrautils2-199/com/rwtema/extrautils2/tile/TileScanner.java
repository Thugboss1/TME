// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.mojang.realmsclient.gui.ChatFormatting;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.google.common.collect.ComparisonChain;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.gui.backend.WidgetText;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonText;
import net.minecraft.client.resources.I18n;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.init.Blocks;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import java.util.HashMap;
import com.rwtema.extrautils2.gui.backend.WidgetScrollBar;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Collection;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.List;
import com.google.common.collect.Lists;
import javax.annotation.Nonnull;
import java.util.Optional;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTTagList;
import java.util.HashSet;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.compatibility.NBTSerializableRegisteredValue;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import net.minecraft.block.Block;
import com.google.common.cache.LoadingCache;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileScanner extends XUTile implements ITickable, IDynamicHandler
{
    private static final LoadingCache<Block, Set<IBlockState>> associatedStates;
    private static final LoadingCache<Block, Set<Block>> associatedBlocks;
    NBTSerializableRegisteredValue<Block> storedBlock;
    NBTSerializable.HashMapSerializable<String, HashSet<String>, NBTTagList> storedPropertyBlacklist;
    NBTSerializable.NBTBoolean redstone;
    
    public TileScanner() {
        this.storedBlock = this.registerNBT("block", new NBTSerializableRegisteredValue<Block>((net.minecraftforge.registries.IForgeRegistry<Block>)ForgeRegistries.BLOCKS));
        this.storedPropertyBlacklist = this.registerNBT("props", new NBTSerializable.HashMapSerializable<String, HashSet<String>, NBTTagList>((Function<String, String>)UnaryOperator.identity(), (Function<String, String>)UnaryOperator.identity(), new Function<HashSet<String>, NBTTagList>() {
            @Override
            public NBTTagList apply(final HashSet<String> v) {
                final NBTTagList list = new NBTTagList();
                for (final String s : v) {
                    if (s != null) {
                        list.func_74742_a((NBTBase)new NBTTagString(s));
                    }
                }
                return list;
            }
        }, new Function<NBTTagList, HashSet<String>>() {
            @Override
            public HashSet<String> apply(final NBTTagList list) {
                final HashSet<String> strings = new HashSet<String>();
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    strings.add(list.func_150307_f(i));
                }
                return strings;
            }
        }));
        this.redstone = this.registerNBT("powered", new NBTSerializable.NBTBoolean());
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerScanner(this);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final boolean b = this.calcCurrentState();
        if (b != this.redstone.value) {
            this.redstone.value = b;
            CompatHelper.notifyNeighborsOfStateChange(this.field_145850_b, this.func_174877_v(), this.getXUBlock());
        }
    }
    
    public boolean calcCurrentState() {
        final IBlockState state = this.getScannedBlockState();
        return this.checkState(state);
    }
    
    @Nonnull
    public IBlockState getScannedBlockState() {
        final EnumFacing side = (EnumFacing)this.getBlockState().func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
        BlockPos offset = this.func_174877_v().func_177972_a(side);
        final TileEntity tileEntity = this.field_145850_b.func_175625_s(offset);
        World world = this.func_145831_w();
        if (tileEntity instanceof IRemoteTarget) {
            final Optional<Pair<World, BlockPos>> targetPos = ((IRemoteTarget)tileEntity).getTargetPos();
            if (targetPos.isPresent()) {
                final Pair<World, BlockPos> pair = targetPos.get();
                world = (World)pair.getLeft();
                offset = (BlockPos)pair.getRight();
            }
        }
        final IBlockState state = world.func_180495_p(offset);
        return state.func_185899_b((IBlockAccess)world, offset);
    }
    
    public boolean checkState(final IBlockState state) {
        return this.matchBlock(state);
    }
    
    public boolean matchBlock(final IBlockState state) {
        final Block storedBlock = this.storedBlock.value;
        if (storedBlock == null) {
            return false;
        }
        final Block block = state.func_177230_c();
        if (!((Set)TileScanner.associatedBlocks.getUnchecked((Object)block)).contains(storedBlock)) {
            return false;
        }
        final List<IProperty<?>> properties = Lists.newArrayList((Iterable)storedBlock.func_176194_O().func_177623_d());
        for (final IProperty property : properties) {
            final HashSet<String> set = this.storedPropertyBlacklist.map.get(property.func_177701_a());
            if (set == null) {
                continue;
            }
            final String name = property.func_177702_a(state.func_177229_b(property));
            if (set.contains(name)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isPowered() {
        return this.redstone.value;
    }
    
    static {
        associatedStates = CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.MINUTES).build((CacheLoader)new CacheLoader<Block, Set<IBlockState>>() {
            public Set<IBlockState> load(@Nonnull final Block key) throws Exception {
                final HashSet<IBlockState> states = new HashSet<IBlockState>();
                states.add(key.func_176223_P());
                final BlockStateContainer blockState = key.func_176194_O();
                states.addAll((Collection<?>)blockState.func_177619_a());
                final Collection<IProperty<?>> properties = blockState.func_177623_d();
                int v;
                do {
                    v = states.size();
                    for (final IProperty property : properties) {
                        final Collection<Comparable> values = property.func_177700_c();
                        for (final Comparable value : values) {
                            final ArrayList<IBlockState> list = Lists.newArrayList();
                            for (final IBlockState state : states) {
                                list.add(state.func_177226_a(property, value));
                            }
                            states.addAll((Collection<?>)list);
                        }
                    }
                } while (states.size() != v);
                return states;
            }
        });
        associatedBlocks = CacheBuilder.newBuilder().expireAfterAccess(2L, TimeUnit.MINUTES).build((CacheLoader)new CacheLoader<Block, Set<Block>>() {
            public Set<Block> load(@Nonnull final Block key) throws Exception {
                final HashSet<Block> blocks = new HashSet<Block>();
                blocks.add(key);
                for (final IBlockState state : (Set)TileScanner.associatedStates.getUnchecked((Object)key)) {
                    blocks.add(state.func_177230_c());
                }
                return blocks;
            }
        });
    }
    
    class ContainerScanner extends DynamicContainerTile
    {
        public static final int BUTTON_HEIGHT = 20;
        public static final int CACHE = 128;
        public static final int NUM_ROWS = 5;
        public static final int BUTTONS_PER_ROW = 4;
        public static final int BUTTON_WIDTH = 80;
        IWidget[][] values;
        MyWidgetClickMCButtonText[] buttonCache;
        PropertyText[] textCache;
        WidgetScrollBar scrollBar;
        HashMap<String, String> currentValues;
        int scrollValue;
        
        public ContainerScanner(final TileScanner tile) {
            super(tile);
            this.buttonCache = new MyWidgetClickMCButtonText[128];
            this.textCache = new PropertyText[128];
            this.currentValues = new HashMap<String, String>();
            this.scrollValue = 0;
            this.addTitle("Block Detector");
            final int w = 210;
            this.addWidget(new WidgetTextData(4, 20, w, 9) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    final Block value = TileScanner.this.storedBlock.value;
                    if (value == null) {
                        packet.writeInt(-1);
                    }
                    else {
                        packet.writeInt(Block.func_149682_b(value));
                    }
                    packet.writeNBT(TileScanner.this.storedPropertyBlacklist.serializeNBT());
                    final IBlockState state = TileScanner.this.getScannedBlockState();
                    final ImmutableMap<IProperty<?>, Comparable<?>> properties = (ImmutableMap<IProperty<?>, Comparable<?>>)state.func_177228_b();
                    packet.writeInt(properties.size());
                    for (final Map.Entry<IProperty<?>, Comparable<?>> entry : properties.entrySet()) {
                        packet.writeString(entry.getKey().func_177701_a());
                        packet.writeString(entry.getKey().func_177702_a((Comparable)entry.getValue()));
                    }
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final int id = packet.readInt();
                    final Block block = (id != -1) ? Block.func_149729_e(id) : null;
                    TileScanner.this.storedBlock.value = block;
                    TileScanner.this.storedPropertyBlacklist.deserializeNBT(packet.readNBT());
                    final int n = packet.readInt();
                    ContainerScanner.this.currentValues.clear();
                    for (int i = 0; i < n; ++i) {
                        ContainerScanner.this.currentValues.put(packet.readString(), packet.readString());
                    }
                    ContainerScanner.this.assignValues();
                    if (block == Blocks.field_150350_a) {
                        return Lang.translate("Current Block: ") + I18n.func_135052_a("createWorld.customize.flat.air", new Object[0]);
                    }
                    if (block != null) {
                        return Lang.translate("Current Block: ") + block.func_149732_F();
                    }
                    return Lang.translate("Current Block: ") + Lang.translate("Unassigned");
                }
            });
            this.addWidget(new WidgetClickMCButtonText(Lang.translate("Set to Current Block"), w + 12, 20, 120, 20) {
                @Nullable
                @Override
                public XUPacketBuffer getPacketToSend(final int mouseButton) {
                    return new XUPacketBuffer();
                }
                
                @Override
                public void receiveClientPacket(final XUPacketBuffer buffer) {
                    final IBlockState scan = TileScanner.this.getScannedBlockState();
                    TileScanner.this.storedBlock.value = scan.func_177230_c();
                    TileScanner.this.storedPropertyBlacklist.map.clear();
                    TileScanner.this.func_70296_d();
                }
            });
            this.addWidget(new WidgetText(4, 48, Lang.translate("Select which properties are allowed")));
            final int y = 56;
            this.addWidget(this.scrollBar = new WidgetScrollBar(328, 56, 100, 0, 0) {
                @Override
                protected void onChange() {
                    for (final MyWidgetClickMCButtonText button : ContainerScanner.this.buttonCache) {
                        button.hide();
                    }
                    for (final PropertyText propertyText : ContainerScanner.this.textCache) {
                        propertyText.hide();
                    }
                    final IWidget[][] values = ContainerScanner.this.values;
                    if (values == null) {
                        return;
                    }
                    for (int i = 0; i < 5; ++i) {
                        final int j = i + ContainerScanner.this.scrollBar.scrollValue;
                        if (j >= 0 && j < values.length) {
                            final IWidget[] rows = values[j];
                            for (int k = 0; k < rows.length; ++k) {
                                final IWidget w = rows[k];
                                if (w instanceof MyWidgetClickMCButtonText) {
                                    ((MyWidgetClickMCButtonText)w).show(5 + k * 80, this.y + i * 20);
                                }
                                else if (w instanceof PropertyText) {
                                    ((PropertyText)w).show(5, this.y + 20 - 10 + i * 20);
                                }
                            }
                        }
                    }
                }
            });
            for (int i = 0; i < this.buttonCache.length; ++i) {
                this.addWidget(this.buttonCache[i] = new MyWidgetClickMCButtonText());
            }
            for (int i = 0; i < this.textCache.length; ++i) {
                this.addWidget(this.textCache[i] = new PropertyText());
            }
            this.addWidget(new WidgetText(4, this.scrollBar.getY() + this.scrollBar.getH() + 4, Lang.translate("[] signifies the current value of the property")));
            this.crop();
            this.validate();
        }
        
        private void assignValues() {
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    for (final MyWidgetClickMCButtonText text : ContainerScanner.this.buttonCache) {
                        text.clear();
                    }
                    for (final PropertyText text2 : ContainerScanner.this.textCache) {
                        text2.clear();
                    }
                    final List<IWidget[]> wRows = new ArrayList<IWidget[]>();
                    final Block value = TileScanner.this.storedBlock.value;
                    int i = 0;
                    int j = 0;
                    if (value != null) {
                        final List<IProperty<?>> properties = Lists.newArrayList((Iterable)value.func_176194_O().func_177623_d());
                        properties.sort((o1, o2) -> ComparisonChain.start().compare((Comparable)o1.func_177699_b().getSimpleName(), (Comparable)o2.func_177699_b().getSimpleName()).compare((Comparable)o1.func_177701_a(), (Comparable)o2.func_177701_a()).result());
                        for (final IProperty property : properties) {
                            final PropertyText propertyText = ContainerScanner.this.textCache[j];
                            ++j;
                            propertyText.setText(StringHelper.capitalizeProp(property.func_177701_a()));
                            wRows.add(new IWidget[] { propertyText });
                            ArrayList<IWidget> w = new ArrayList<IWidget>();
                            for (final Object val : property.func_177700_c()) {
                                final MyWidgetClickMCButtonText button = ContainerScanner.this.buttonCache[i];
                                ++i;
                                button.show(property.func_177701_a(), property.func_177702_a((Comparable)val));
                                w.add(button);
                                if (w.size() == 4) {
                                    wRows.add(w.toArray(new IWidget[0]));
                                    w = new ArrayList<IWidget>();
                                }
                            }
                            if (!w.isEmpty()) {
                                wRows.add(w.toArray(new IWidget[0]));
                            }
                        }
                    }
                    ContainerScanner.this.values = wRows.toArray(new IWidget[wRows.size()][]);
                    ContainerScanner.this.scrollBar.setValues(0, Math.max(0, ContainerScanner.this.values.length - 5));
                }
            });
        }
        
        private class PropertyText extends WidgetText
        {
            boolean visible;
            
            public PropertyText() {
                super(0, 0, "", 320);
                this.visible = false;
            }
            
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                if (this.visible) {
                    super.renderBackground(manager, gui, guiLeft, guiTop);
                }
            }
            
            public void hide() {
                this.visible = false;
            }
            
            public void show(final int x, final int y) {
                this.x = x;
                this.y = y;
                this.visible = true;
            }
            
            public void setText(final String text) {
                this.msg = text;
            }
            
            public void clear() {
                this.msg = "";
                this.visible = false;
                this.x = 0;
                this.y = 0;
            }
        }
        
        private class MyWidgetClickMCButtonText extends WidgetClickMCButtonText
        {
            String property;
            String value;
            boolean visible;
            
            public MyWidgetClickMCButtonText() {
                super("", 0, 0, 80, 20);
            }
            
            @Nullable
            @Override
            public XUPacketBuffer getPacketToSend(final int mouseButton) {
                if (this.property != null && this.value != null) {
                    final XUPacketBuffer buffer = new XUPacketBuffer();
                    buffer.writeBoolean(DynamicGui.func_146272_n());
                    buffer.writeString(this.property);
                    buffer.writeString(this.value);
                    return buffer;
                }
                return null;
            }
            
            @Override
            public void receiveClientPacket(final XUPacketBuffer buffer) {
                final boolean shift = buffer.readBoolean();
                final String prop = buffer.readString();
                final String val = buffer.readString();
                final IBlockState state = TileScanner.this.getScannedBlockState();
                final Block block = state.func_177230_c();
                final Optional<IProperty<?>> any = block.func_176194_O().func_177623_d().stream().filter(iProperty -> iProperty.func_177701_a().equals(prop)).findAny();
                if (any.isPresent()) {
                    if (shift) {
                        final HashSet<String> set = new HashSet<String>();
                        final IProperty property = any.get();
                        for (final Object comparable : property.func_177700_c()) {
                            final String name = property.func_177702_a((Comparable)comparable);
                            if (!val.equals(name)) {
                                set.add(name);
                            }
                        }
                        TileScanner.this.storedPropertyBlacklist.map.put(prop, set);
                    }
                    else {
                        HashSet<String> set = TileScanner.this.storedPropertyBlacklist.map.get(prop);
                        if (set == null) {
                            set = new HashSet<String>();
                            set.add(val);
                            TileScanner.this.storedPropertyBlacklist.map.put(prop, set);
                        }
                        else if (set.contains(val)) {
                            set.remove(val);
                            if (set.isEmpty()) {
                                TileScanner.this.storedPropertyBlacklist.map.remove(prop);
                            }
                        }
                        else {
                            set.add(val);
                        }
                    }
                }
            }
            
            public void hide() {
                this.visible = false;
            }
            
            public void show(final String property, final String value) {
                this.property = property;
                this.value = value;
                this.mouseOver = false;
                this.visible = true;
                final HashSet<String> set = TileScanner.this.storedPropertyBlacklist.map.get(property);
                String s = StringHelper.capitalizeProp(value);
                if (value.equals(ContainerScanner.this.currentValues.get(property))) {
                    s = "[" + s + "]";
                }
                if (set != null && set.contains(value)) {
                    this.text = ChatFormatting.STRIKETHROUGH + s + ChatFormatting.RESET;
                }
                else {
                    this.text = s;
                }
            }
            
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                if (this.visible && this.property != null && this.value != null) {
                    super.renderBackground(manager, gui, guiLeft, guiTop);
                }
            }
            
            @Override
            public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                if (this.visible && this.property != null && this.value != null) {
                    super.renderForeground(manager, gui, guiLeft, guiTop);
                }
            }
            
            public void show(final int x, final int y) {
                this.x = x;
                this.y = y;
                this.mouseOver = false;
                this.visible = true;
            }
            
            public void clear() {
                this.visible = false;
                this.property = null;
                this.value = null;
            }
        }
    }
}
