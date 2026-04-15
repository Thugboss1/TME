// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import java.util.Arrays;
import forestry.api.core.IErrorSource;
import java.util.Set;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.biome.Biome;
import java.util.HashSet;
import forestry.core.render.ColourProperties;
import java.util.Locale;
import forestry.core.utils.Translator;
import java.util.Collection;
import java.util.Iterator;
import forestry.core.gui.widgets.Widget;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import forestry.apiculture.inventory.ItemInventoryHabitatLocator;
import net.minecraftforge.common.BiomeDictionary;
import com.google.common.collect.LinkedListMultimap;
import forestry.core.gui.GuiForestry;

public class GuiHabitatLocator extends GuiForestry<ContainerHabitatLocator>
{
    private static final LinkedListMultimap<String, BiomeDictionary.Type> habitats;
    private final ItemInventoryHabitatLocator itemInventory;
    private final List<HabitatSlot> habitatSlots;
    private int startX;
    private int startY;
    
    public GuiHabitatLocator(final EntityPlayer player, final ItemInventoryHabitatLocator itemInventory) {
        super("textures/gui/biomefinder.png", new ContainerHabitatLocator(player, itemInventory));
        this.habitatSlots = new ArrayList<HabitatSlot>(GuiHabitatLocator.habitats.size());
        this.itemInventory = itemInventory;
        this.field_146999_f = 176;
        this.field_147000_g = 184;
        int slot = 0;
        for (final String habitatName : GuiHabitatLocator.habitats.keySet()) {
            int x;
            int y;
            if (slot > 5) {
                x = 18 + (slot - 6) * 20;
                y = 50;
            }
            else {
                x = 18 + slot * 20;
                y = 32;
            }
            final Collection<BiomeDictionary.Type> biomes = GuiHabitatLocator.habitats.get((Object)habitatName);
            final HabitatSlot habitatSlot = new HabitatSlot(this.widgetManager, x, y, habitatName, biomes);
            this.habitatSlots.add(habitatSlot);
            this.widgetManager.add(habitatSlot);
            ++slot;
        }
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final String str = Translator.translateToLocal("item.for.habitat_locator.name").toUpperCase(Locale.ENGLISH);
        this.field_146289_q.func_78276_b(str, this.startX + 8 + this.textLayout.getCenteredOffset(str, 138), this.startY + 16, ColourProperties.INSTANCE.get("gui.screen"));
        final Set<BiomeDictionary.Type> activeBiomeTypes = new HashSet<BiomeDictionary.Type>();
        for (final Biome biome : this.itemInventory.getBiomesToSearch()) {
            final Set<BiomeDictionary.Type> biomeTypes = BiomeDictionary.getTypes(biome);
            activeBiomeTypes.addAll(biomeTypes);
        }
        for (final HabitatSlot habitatSlot : this.habitatSlots) {
            habitatSlot.setActive(activeBiomeTypes);
        }
        for (final HabitatSlot slot : this.habitatSlots) {
            slot.draw(this.startX, this.startY);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.startX = (this.field_146294_l - this.field_146999_f) / 2;
        this.startY = (this.field_146295_m - this.field_147000_g) / 2;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.itemInventory);
        this.addHintLedger("habitat.locator");
    }
    
    static {
        (habitats = LinkedListMultimap.create()).putAll((Object)"Ocean", (Iterable)Arrays.asList(BiomeDictionary.Type.OCEAN, BiomeDictionary.Type.BEACH));
        GuiHabitatLocator.habitats.put((Object)"Plains", (Object)BiomeDictionary.Type.PLAINS);
        GuiHabitatLocator.habitats.put((Object)"Desert", (Object)BiomeDictionary.Type.SANDY);
        GuiHabitatLocator.habitats.putAll((Object)"Forest", (Iterable)Arrays.asList(BiomeDictionary.Type.FOREST, BiomeDictionary.Type.RIVER));
        GuiHabitatLocator.habitats.put((Object)"Jungle", (Object)BiomeDictionary.Type.JUNGLE);
        GuiHabitatLocator.habitats.put((Object)"Taiga", (Object)BiomeDictionary.Type.CONIFEROUS);
        GuiHabitatLocator.habitats.put((Object)"Hills", (Object)BiomeDictionary.Type.MOUNTAIN);
        GuiHabitatLocator.habitats.put((Object)"Swamp", (Object)BiomeDictionary.Type.SWAMP);
        GuiHabitatLocator.habitats.put((Object)"Snow", (Object)BiomeDictionary.Type.SNOWY);
        GuiHabitatLocator.habitats.put((Object)"Mushroom", (Object)BiomeDictionary.Type.MUSHROOM);
        GuiHabitatLocator.habitats.put((Object)"Nether", (Object)BiomeDictionary.Type.NETHER);
        GuiHabitatLocator.habitats.put((Object)"End", (Object)BiomeDictionary.Type.END);
    }
}
