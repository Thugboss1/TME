// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.font;

import java.util.Map;
import org.lwjgl.opengl.GL11;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.util.ResourceLocation;
import cofh.core.proxy.ProxyClient;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import com.google.common.collect.Iterables;
import com.mojang.authlib.properties.Property;
import cofh.core.render.FontRendererCore;
import java.util.HashMap;
import com.mojang.authlib.GameProfile;

public class RenderPlayerFace implements ICustomCharRenderer
{
    static GameProfile profile;
    private static final HashMap<GameProfile, GameProfile> textureCache;
    public static final char CHAR_FACE = '\u0378';
    
    public static char init(final FontRendererCore render) {
        final RenderPlayerFace renderPlayerFace = new RenderPlayerFace();
        render.renderOverrides.put('\u0378', (Object)renderPlayerFace);
        return '\u0378';
    }
    
    public static GameProfile loadTextures(GameProfile profile) {
        if (profile == null) {
            return null;
        }
        if (profile.isComplete()) {
            final GameProfile newProfile = RenderPlayerFace.textureCache.get(profile);
            if (newProfile != null) {
                return newProfile;
            }
            if (!profile.getProperties().containsKey((Object)"textures")) {
                final Property property = (Property)Iterables.getFirst((Iterable)profile.getProperties().get((Object)"textures"), (Object)null);
                if (property == null) {
                    profile = Minecraft.func_71410_x().func_152347_ac().fillProfileProperties(profile, true);
                    RenderPlayerFace.textureCache.put(profile, profile);
                }
            }
        }
        return profile;
    }
    
    public static FontRendererCore loadProfile(final ItemStack item) {
        GameProfile profile = SecurityHelper.getOwner(item);
        if (profile == SecurityHelper.UNKNOWN_GAME_PROFILE) {
            profile = null;
        }
        return setProfile(profile);
    }
    
    private static FontRendererCore setProfile(final GameProfile gameProfile) {
        RenderPlayerFace.profile = ((gameProfile != null) ? loadTextures(gameProfile) : null);
        return ProxyClient.fontRenderer;
    }
    
    @Override
    public float renderChar(final char letter, final boolean italicFlag, final float x, final float y, final FontRendererCore fontRenderer) {
        ResourceLocation resourcelocation = new ResourceLocation("textures/entity/steve.png");
        if (RenderPlayerFace.profile != null) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final Map map = minecraft.func_152342_ad().func_152788_a(RenderPlayerFace.profile);
            if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                resourcelocation = minecraft.func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
            }
        }
        fontRenderer.bindTexture(resourcelocation);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final float italicOffset = italicFlag ? 1.0f : 0.0f;
        final float innerFace = 0.0f;
        GL11.glBegin(5);
        final float width = 64.0f;
        final float height = 64.0f;
        GL11.glTexCoord2f(8.0f / width, 8.0f / height);
        GL11.glVertex3f(x + innerFace + italicOffset, y + innerFace, 0.0f);
        GL11.glTexCoord2f(8.0f / width, 16.0f / height);
        GL11.glVertex3f(x + innerFace - italicOffset, y + 7.99f - innerFace, 0.0f);
        GL11.glTexCoord2f(16.0f / width, 8.0f / height);
        GL11.glVertex3f(x + 7.99f - innerFace + italicOffset, y + innerFace, 0.0f);
        GL11.glTexCoord2f(16.0f / width, 16.0f / height);
        GL11.glVertex3f(x + 7.99f - innerFace - italicOffset, y + 7.99f - innerFace, 0.0f);
        GL11.glEnd();
        final float hatZ = 0.01f;
        final float outerFace = 0.44444445f;
        GL11.glBegin(5);
        GL11.glTexCoord2f(40.0f / width, 8.0f / height);
        GL11.glVertex3f(x + italicOffset - outerFace, y - outerFace, hatZ);
        GL11.glTexCoord2f(40.0f / width, 16.0f / height);
        GL11.glVertex3f(x - italicOffset - outerFace, y + 7.99f + outerFace, hatZ);
        GL11.glTexCoord2f(48.0f / width, 8.0f / height);
        GL11.glVertex3f(x + 7.99f + italicOffset + outerFace, y - outerFace, hatZ);
        GL11.glTexCoord2f(48.0f / width, 16.0f / height);
        GL11.glVertex3f(x + 7.99f - italicOffset + outerFace, y + 7.99f + outerFace, hatZ);
        GL11.glEnd();
        fontRenderer.resetColor();
        return 8.02f;
    }
    
    @Override
    public int getCharWidth(final char letter, final FontRendererCore fontRenderer) {
        return 8;
    }
    
    static {
        textureCache = new HashMap<GameProfile, GameProfile>();
    }
}
