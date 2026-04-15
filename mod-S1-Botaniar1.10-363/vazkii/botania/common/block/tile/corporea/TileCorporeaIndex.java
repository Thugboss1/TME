// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.common.advancements.CorporeaRequestTrigger;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import org.apache.commons.lang3.text.WordUtils;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.corporea.CorporeaIndexRequestEvent;
import net.minecraftforge.event.ServerChatEvent;
import vazkii.botania.api.corporea.ICorporeaAutoCompleteController;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.corporea.CorporeaHelper;
import vazkii.botania.api.corporea.ICorporeaSpark;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import java.util.regex.Pattern;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.ITickable;
import vazkii.botania.api.corporea.ICorporeaRequestor;

public class TileCorporeaIndex extends TileCorporeaBase implements ICorporeaRequestor, ITickable
{
    public static final double RADIUS = 2.5;
    private static InputHandler input;
    private static final Set<TileCorporeaIndex> serverIndexes;
    private static final Set<TileCorporeaIndex> clientIndexes;
    private static final Map<Pattern, IRegexStacker> patterns;
    public int ticks;
    public int ticksWithCloseby;
    public float closeby;
    public boolean hasCloseby;
    
    public TileCorporeaIndex() {
        this.ticks = 0;
        this.ticksWithCloseby = 0;
        this.closeby = 0.0f;
    }
    
    public void func_73660_a() {
        final double x = this.field_174879_c.func_177958_n() + 0.5;
        final double y = this.field_174879_c.func_177956_o() + 0.5;
        final double z = this.field_174879_c.func_177952_p() + 0.5;
        final List<EntityPlayer> players = this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(x - 2.5, y - 2.5, z - 2.5, x + 2.5, y + 2.5, z + 2.5));
        this.hasCloseby = false;
        for (final EntityPlayer player : players) {
            if (isInRangeOfIndex(player, this)) {
                this.hasCloseby = true;
                break;
            }
        }
        final float step = 0.2f;
        ++this.ticks;
        if (this.hasCloseby) {
            ++this.ticksWithCloseby;
            if (this.closeby < 1.0f) {
                this.closeby += step;
            }
        }
        else if (this.closeby > 0.0f) {
            this.closeby -= step;
        }
        if (!this.func_145837_r()) {
            addIndex(this);
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        removeIndex(this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        removeIndex(this);
    }
    
    @Override
    public void doCorporeaRequest(final Object request, final int count, final ICorporeaSpark spark) {
        if (!(request instanceof String)) {
            return;
        }
        final List<ItemStack> stacks = CorporeaHelper.requestItem((String)request, count, spark, true);
        spark.onItemsRequested(stacks);
        for (final ItemStack stack : stacks) {
            if (!stack.func_190926_b()) {
                final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, stack);
                this.field_145850_b.func_72838_d((Entity)item);
            }
        }
    }
    
    public static boolean isInRangeOfIndex(final EntityPlayer player, final TileCorporeaIndex index) {
        return player.field_70170_p.field_73011_w.getDimension() == index.field_145850_b.field_73011_w.getDimension() && MathHelper.pointDistancePlane(index.func_174877_v().func_177958_n() + 0.5, index.func_174877_v().func_177952_p() + 0.5, player.field_70165_t, player.field_70161_v) < 2.5 && Math.abs(index.func_174877_v().func_177956_o() + 0.5 - player.field_70163_u + (player.field_70170_p.field_72995_K ? 0.0 : 1.6)) < 5.0;
    }
    
    public static void addPattern(final String pattern, final IRegexStacker stacker) {
        TileCorporeaIndex.patterns.put(Pattern.compile(pattern), stacker);
    }
    
    public static int i(final Matcher m, final int g) {
        try {
            final int i = Math.abs(Integer.parseInt(m.group(g)));
            return i;
        }
        catch (final NumberFormatException e) {
            return 0;
        }
    }
    
    public static InputHandler getInputHandler() {
        if (TileCorporeaIndex.input == null) {
            TileCorporeaIndex.input = new InputHandler();
        }
        return TileCorporeaIndex.input;
    }
    
    private static void addIndex(final TileCorporeaIndex index) {
        final Set<TileCorporeaIndex> set = index.field_145850_b.field_72995_K ? TileCorporeaIndex.clientIndexes : TileCorporeaIndex.serverIndexes;
        set.add(index);
    }
    
    private static void removeIndex(final TileCorporeaIndex index) {
        final Set<TileCorporeaIndex> set = index.field_145850_b.field_72995_K ? TileCorporeaIndex.clientIndexes : TileCorporeaIndex.serverIndexes;
        set.remove(index);
    }
    
    static {
        serverIndexes = Collections.newSetFromMap(new WeakHashMap<TileCorporeaIndex, Boolean>());
        clientIndexes = Collections.newSetFromMap(new WeakHashMap<TileCorporeaIndex, Boolean>());
        patterns = new LinkedHashMap<Pattern, IRegexStacker>();
        addPattern("(.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 1;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("a??n?? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 1;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(\\d+)x?(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return TileCorporeaIndex.i(m, 1);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(2);
            }
        });
        addPattern("(?:a )?stack(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 64;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(\\d+)x?? stacks?(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 64 * TileCorporeaIndex.i(m, 1);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(2);
            }
        });
        addPattern("(?:a )?stack (?:(?:and)|(?:\\+)) (\\d+)(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 64 + TileCorporeaIndex.i(m, 1);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(2);
            }
        });
        addPattern("(\\d+)x?? stacks? (?:(?:and)|(?:\\+)) (\\d+)x?(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 64 * TileCorporeaIndex.i(m, 1) + TileCorporeaIndex.i(m, 2);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(3);
            }
        });
        addPattern("(?:a )?half (?:of )?(?:a )?stack(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 32;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(?:a )?quarter (?:of )?(?:a )?stack(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 16;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(?:a )?dozen(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 12;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(\\d+)x?? dozens?(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 12 * TileCorporeaIndex.i(m, 1);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(2);
            }
        });
        addPattern("(?:all|every) (?:(?:of|the) )?(.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return Integer.MAX_VALUE;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(?:the )?answer to life,? the universe and everything (?:of )?(.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 42;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(?:a )?nice (?:of )?(.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 69;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
        addPattern("(\\d+)x?? nices?(?: of)? (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 69 * TileCorporeaIndex.i(m, 1);
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(2);
            }
        });
        addPattern("(?:count|show|display|tell) (.+)", new IRegexStacker() {
            @Override
            public int getCount(final Matcher m) {
                return 0;
            }
            
            @Override
            public String getName(final Matcher m) {
                return m.group(1);
            }
        });
    }
    
    public static final class InputHandler implements ICorporeaAutoCompleteController
    {
        public InputHandler() {
            CorporeaHelper.registerAutoCompleteController(this);
        }
        
        @SubscribeEvent(priority = EventPriority.HIGHEST)
        public void onChatMessage(final ServerChatEvent event) {
            final List<TileCorporeaIndex> nearbyIndexes = getNearbyIndexes((EntityPlayer)event.getPlayer());
            if (!nearbyIndexes.isEmpty()) {
                final String msg = event.getMessage().toLowerCase().trim();
                for (final TileCorporeaIndex index : nearbyIndexes) {
                    final ICorporeaSpark spark = index.getSpark();
                    if (spark != null) {
                        String name = "";
                        int count = 0;
                        for (final Pattern pattern : TileCorporeaIndex.patterns.keySet()) {
                            final Matcher matcher = pattern.matcher(msg);
                            if (matcher.matches()) {
                                final IRegexStacker stacker = TileCorporeaIndex.patterns.get(pattern);
                                count = stacker.getCount(matcher);
                                name = stacker.getName(matcher).toLowerCase().trim();
                                pattern.toString();
                            }
                        }
                        if (name.equals("this")) {
                            final ItemStack stack = event.getPlayer().func_184614_ca();
                            if (!stack.func_190926_b()) {
                                name = stack.func_82833_r().toLowerCase().trim();
                            }
                        }
                        final CorporeaIndexRequestEvent indexReqEvent = new CorporeaIndexRequestEvent(event.getPlayer(), name, count, spark);
                        if (MinecraftForge.EVENT_BUS.post((Event)indexReqEvent)) {
                            continue;
                        }
                        index.doCorporeaRequest(name, count, spark);
                        event.getPlayer().func_145747_a(new TextComponentTranslation("botaniamisc.requestMsg", new Object[] { count, WordUtils.capitalizeFully(name), CorporeaHelper.lastRequestMatches, CorporeaHelper.lastRequestExtractions }).func_150255_a(new Style().func_150238_a(TextFormatting.LIGHT_PURPLE)));
                        CorporeaRequestTrigger.INSTANCE.trigger(event.getPlayer(), event.getPlayer().func_71121_q(), index.func_174877_v(), CorporeaHelper.lastRequestExtractions);
                    }
                }
                event.setCanceled(true);
            }
        }
        
        public static List<TileCorporeaIndex> getNearbyIndexes(final EntityPlayer player) {
            return (List)(player.field_70170_p.field_72995_K ? TileCorporeaIndex.clientIndexes : TileCorporeaIndex.serverIndexes).stream().filter(i -> TileCorporeaIndex.isInRangeOfIndex(player, i)).collect(Collectors.toList());
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public boolean shouldAutoComplete() {
            return !getNearbyIndexes((EntityPlayer)Minecraft.func_71410_x().field_71439_g).isEmpty();
        }
    }
    
    public interface IRegexStacker
    {
        int getCount(final Matcher p0);
        
        String getName(final Matcher p0);
    }
}
