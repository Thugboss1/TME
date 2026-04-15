// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.gui;

import com.google.common.cache.CacheBuilder;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import thaumcraft.client.lib.UtilsFX;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.concurrent.ExecutionException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeUtil;
import net.minecraft.init.Biomes;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketInteractGUI;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.client.gui.component.ButtonSpinner;
import net.minecraft.inventory.Container;
import thecodex6824.thaumicaugmentation.common.container.ContainerArcaneTerraformer;
import thaumcraft.api.aspects.Aspect;
import it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap;
import net.minecraft.item.ItemStack;
import com.google.common.cache.Cache;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIArcaneTerraformer extends GuiContainer
{
    protected static final ResourceLocation TEXTURE;
    protected static final Cache<ItemStack, Object2IntAVLTreeMap<Aspect>> COSTS;
    protected boolean buttonsDisabled;
    
    public GUIArcaneTerraformer(final ContainerArcaneTerraformer c) {
        super((Container)c);
        this.field_147000_g = 176;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final ContainerArcaneTerraformer c = (ContainerArcaneTerraformer)this.field_147002_h;
        this.field_146292_n.add(new ButtonSpinner(0, this.field_147003_i + this.field_146999_f - 64, (this.field_146295_m - this.field_147000_g) / 2 + 27, 48) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("thaumicaugmentation.text.terraformer_radius", new Object[0]).func_150254_d();
            }
            
            @Override
            public String getDisplayedValue() {
                return Integer.toString(c.getTile().getRadius());
            }
            
            @Override
            public void onDecrement() {
                c.getTile().setRadius(c.getTile().getRadius() - 1);
                this.sync();
                GUIArcaneTerraformer.COSTS.invalidateAll();
            }
            
            @Override
            public void onIncrement() {
                c.getTile().setRadius(c.getTile().getRadius() + 1);
                this.sync();
                GUIArcaneTerraformer.COSTS.invalidateAll();
            }
            
            protected void sync() {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, c.getTile().getRadius()));
            }
        });
        this.field_146292_n.add(new ButtonSpinner(1, this.field_147003_i + this.field_146999_f - 64, (this.field_146295_m - this.field_147000_g) / 2 + 57, 48) {
            @Override
            public String getLabel() {
                return new TextComponentTranslation("thaumicaugmentation.text.terraformer_circle_mode", new Object[0]).func_150254_d();
            }
            
            @Override
            public String getDisplayedValue() {
                return c.getTile().isCircle() ? new TextComponentTranslation("thaumicaugmentation.text.terraformer_circle", new Object[0]).func_150254_d() : new TextComponentTranslation("thaumicaugmentation.text.terraformer_square", new Object[0]).func_150254_d();
            }
            
            @Override
            public void onDecrement() {
                c.getTile().setCircle(!c.getTile().isCircle());
                this.sync();
                GUIArcaneTerraformer.COSTS.invalidateAll();
            }
            
            @Override
            public void onIncrement() {
                c.getTile().setCircle(!c.getTile().isCircle());
                this.sync();
                GUIArcaneTerraformer.COSTS.invalidateAll();
            }
            
            protected void sync() {
                TANetwork.INSTANCE.sendToServer((IMessage)new PacketInteractGUI(this.field_146127_k, c.getTile().isCircle() ? 1 : 0));
            }
        });
    }
    
    public void func_73876_c() {
        final ContainerArcaneTerraformer c = (ContainerArcaneTerraformer)this.field_147002_h;
        if (c.getTile().isRunning() != this.buttonsDisabled) {
            this.buttonsDisabled = c.getTile().isRunning();
            for (final GuiButton button : this.field_146292_n) {
                button.field_146124_l = !this.buttonsDisabled;
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GUIArcaneTerraformer.TEXTURE);
        final int width = (this.field_146294_l - this.field_146999_f) / 2;
        final int height = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(width, height, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        RenderHelper.func_74518_a();
        final ContainerArcaneTerraformer container = (ContainerArcaneTerraformer)this.field_147002_h;
        final TileArcaneTerraformer tile = container.getTile();
        if (container.func_75139_a(0).func_75216_d()) {
            final ItemStack stack = this.field_147002_h.func_75139_a(0).func_75211_c();
            final IBiomeSelector selected = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
            if (selected != null && !selected.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                Object2IntAVLTreeMap<Aspect> costs = null;
                try {
                    costs = (Object2IntAVLTreeMap<Aspect>)GUIArcaneTerraformer.COSTS.get((Object)stack, () -> {
                        final boolean reset = selected.getBiomeID().equals((Object)IBiomeSelector.RESET);
                        Biome changeTo = (Biome)(reset ? BiomeUtil.getNaturalBiome(tile.func_145831_w(), tile.func_174877_v(), Biomes.field_76772_c) : Biome.field_185377_q.func_82594_a((Object)selected.getBiomeID()));
                        final Object2IntAVLTreeMap<Aspect> map = (Object2IntAVLTreeMap<Aspect>)new Object2IntAVLTreeMap((a1, a2) -> a1.getName().compareTo(a2.getName()));
                        final BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos(0, 0, 0);
                        int extra = 0;
                        for (int x = -tile.getRadius(); x < tile.getRadius(); ++x) {
                            for (int z = -tile.getRadius(); z < tile.getRadius(); ++z) {
                                if (!tile.isCircle() || x * x + z * z < tile.getRadius() * tile.getRadius()) {
                                    check.func_181079_c(tile.func_174877_v().func_177958_n() + x, tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p() + z);
                                    if (reset) {
                                        changeTo = BiomeUtil.getNaturalBiome(tile.func_145831_w(), (BlockPos)check, Biomes.field_76772_c);
                                    }
                                    if (!BiomeUtil.areBiomesSame(tile.func_145831_w(), (BlockPos)check, changeTo)) {
                                        BiomeDictionary.getTypes(changeTo).iterator();
                                        final Iterator iterator3;
                                        while (iterator3.hasNext()) {
                                            final BiomeDictionary.Type type = iterator3.next();
                                            final Aspect aspect = BiomeUtil.getAspectForType(type, Aspect.EXCHANGE);
                                            if (aspect != null) {
                                                if (aspect == Aspect.ORDER || aspect == Aspect.ENTROPY) {
                                                    map.addTo((Object)Aspect.EXCHANGE, 1);
                                                }
                                                else if (aspect.isPrimal() || aspect == Aspect.EXCHANGE) {
                                                    map.addTo((Object)aspect, 1);
                                                }
                                                else {
                                                    continue;
                                                }
                                            }
                                        }
                                        ++extra;
                                    }
                                }
                            }
                        }
                        if (extra > 0) {
                            map.addTo((Object)Aspect.EXCHANGE, extra);
                        }
                        return map;
                    });
                }
                catch (final ExecutionException ex) {
                    ThaumicAugmentation.getLogger().error("Something threw an exception when it really should not have!");
                    throw new RuntimeException(ex);
                }
                if (!costs.isEmpty()) {
                    GlStateManager.func_179147_l();
                    int drawX = 14;
                    int drawY = 14;
                    for (final Object2IntMap.Entry<Aspect> entry : costs.object2IntEntrySet()) {
                        UtilsFX.drawTag(drawX, drawY, (Aspect)entry.getKey(), (float)entry.getIntValue(), 0, 0.0);
                        drawX += 17;
                        if (drawX > 31) {
                            drawX = 14;
                            drawY += 17;
                        }
                    }
                    GlStateManager.func_179084_k();
                }
            }
        }
        for (final GuiButton button : this.field_146292_n) {
            if (button.func_146115_a()) {
                button.func_146111_b(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
                break;
            }
        }
        RenderHelper.func_74519_b();
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/gui/arcane_terraformer.png");
        COSTS = CacheBuilder.newBuilder().maximumSize(25L).concurrencyLevel(1).build();
    }
}
