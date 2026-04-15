// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud;

import com.google.gson.GsonBuilder;
import net.minecraftforge.fml.common.Loader;
import java.awt.Color;
import java.util.Random;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.io.Reader;
import com.google.common.reflect.TypeToken;
import java.io.FileReader;
import java.util.Iterator;
import java.io.FileWriter;
import com.google.common.collect.Maps;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.List;
import javax.vecmath.Vector2f;
import WayofTime.bloodmagic.client.hud.element.HUDElement;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.gson.Gson;
import java.io.File;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic", value = { Side.CLIENT })
public class ElementRegistry
{
    private static final File CONFIG;
    private static final Gson GSON;
    private static final Map<ResourceLocation, HUDElement> HUD_ELEMENTS;
    private static final Map<HUDElement, ResourceLocation> REVERSE;
    private static final Map<ResourceLocation, ElementInfo> ELEMENT_INFO;
    
    public static void registerHandler(final ResourceLocation key, final HUDElement element, final Vector2f defaultPosition) {
        ElementRegistry.HUD_ELEMENTS.put(key, element);
        ElementRegistry.REVERSE.put(element, key);
        ElementRegistry.ELEMENT_INFO.put(key, new ElementInfo(defaultPosition, getRandomColor()));
    }
    
    public static void resetPos() {
        ElementRegistry.ELEMENT_INFO.values().forEach(ElementInfo::resetPosition);
    }
    
    public static List<HUDElement> getElements() {
        return (List<HUDElement>)ImmutableList.copyOf((Collection)ElementRegistry.HUD_ELEMENTS.values());
    }
    
    public static ResourceLocation getKey(final HUDElement element) {
        return ElementRegistry.REVERSE.get(element);
    }
    
    public static int getColor(final ResourceLocation element) {
        return ElementRegistry.ELEMENT_INFO.getOrDefault(element, ElementInfo.DUMMY).getBoxColor();
    }
    
    public static Vector2f getPosition(final ResourceLocation element) {
        return ElementRegistry.ELEMENT_INFO.get(element).getPosition();
    }
    
    public static void setPosition(final ResourceLocation element, final Vector2f point) {
        ElementRegistry.ELEMENT_INFO.compute(element, (resourceLocation, elementInfo) -> {
            if (elementInfo == null) {
                return new ElementInfo(point, getRandomColor());
            }
            else {
                elementInfo.setPosition(point);
                return elementInfo;
            }
        });
    }
    
    public static void save(final Map<ResourceLocation, Vector2f> newLocations) {
        newLocations.forEach((k, v) -> {
            final ElementInfo info = ElementRegistry.ELEMENT_INFO.get(k);
            if (info != null) {
                info.setPosition(v);
            }
            return;
        });
        final Map<String, Vector2f> toWrite = Maps.newHashMap();
        for (final Map.Entry<ResourceLocation, ElementInfo> entry : ElementRegistry.ELEMENT_INFO.entrySet()) {
            toWrite.put(entry.getKey().toString(), entry.getValue().getPosition());
        }
        final String json = ElementRegistry.GSON.toJson((Object)toWrite);
        try (final FileWriter writer = new FileWriter(ElementRegistry.CONFIG)) {
            writer.write(json);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void readConfig() {
        if (!ElementRegistry.CONFIG.exists()) {
            return;
        }
        try (final FileReader reader = new FileReader(ElementRegistry.CONFIG)) {
            final Map<String, Vector2f> toLoad = (Map<String, Vector2f>)ElementRegistry.GSON.fromJson((Reader)reader, new TypeToken<Map<String, Vector2f>>() {}.getType());
            for (final Map.Entry<String, Vector2f> entry : toLoad.entrySet()) {
                final ElementInfo info = ElementRegistry.ELEMENT_INFO.get(new ResourceLocation((String)entry.getKey()));
                if (info != null) {
                    info.setPosition(entry.getValue());
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onRenderOverlay(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.HOTBAR) {
            final ScaledResolution resolution = new ScaledResolution(Minecraft.func_71410_x());
            for (final HUDElement element : ElementRegistry.HUD_ELEMENTS.values()) {
                if (!element.shouldRender(Minecraft.func_71410_x())) {
                    continue;
                }
                final Vector2f position = ElementRegistry.ELEMENT_INFO.get(getKey(element)).getPosition();
                int xPos = (int)(resolution.func_78327_c() * position.x);
                if (xPos - element.getWidth() < 0) {
                    xPos *= 2;
                }
                if (xPos + element.getWidth() > resolution.func_78326_a()) {
                    xPos -= element.getWidth();
                }
                int yPos = (int)(resolution.func_78324_d() * position.y);
                if (yPos - element.getHeight() < 0) {
                    yPos *= 2;
                }
                if (yPos + element.getHeight() > resolution.func_78328_b()) {
                    yPos -= element.getHeight();
                }
                element.draw(event.getResolution(), event.getPartialTicks(), xPos, yPos);
            }
        }
    }
    
    public static int getRandomColor() {
        final Random rand = new Random();
        final float r = rand.nextFloat() / 2.0f + 0.5f;
        final float g = rand.nextFloat() / 2.0f + 0.5f;
        final float b = rand.nextFloat() / 2.0f + 0.5f;
        final float a = 0.5f;
        return new Color(r, g, b, a).getRGB();
    }
    
    static {
        CONFIG = new File(Loader.instance().getConfigDir(), "bloodmagic/hud_elements.json");
        GSON = new GsonBuilder().setPrettyPrinting().create();
        HUD_ELEMENTS = Maps.newLinkedHashMap();
        REVERSE = Maps.newHashMap();
        ELEMENT_INFO = Maps.newHashMap();
    }
}
