// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.resources.IResource;
import java.io.InputStream;
import com.google.gson.JsonSyntaxException;
import java.util.function.Consumer;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileNotFoundException;
import java.util.Set;
import java.io.IOException;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Iterator;
import net.minecraft.client.renderer.entity.RenderManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.Render;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.Entity;
import xaero.common.minimap.render.MinimapRendererHelper;
import net.minecraft.client.shader.Framebuffer;
import java.util.HashMap;
import xaero.common.minimap.render.radar.resource.EntityIconModelConfig;
import com.google.gson.Gson;
import xaero.common.minimap.render.radar.resource.EntityIconDefinition;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class EntityIconManager
{
    private EntityIconPrerenderer prerenderer;
    private Map<ResourceLocation, EntityIconDefinition> iconDefinitions;
    private Map<String, Integer> cachedTextures;
    private Map<String, Integer> cachedResourceTextures;
    private boolean canPrerender;
    private Gson gson;
    private StringBuilder entityStringBuilder;
    private EntityIconModelConfig defaultModelConfig;
    
    public EntityIconManager(final EntityIconPrerenderer prerenderer) {
        this.prerenderer = prerenderer;
        this.iconDefinitions = new HashMap<ResourceLocation, EntityIconDefinition>();
        this.cachedTextures = new HashMap<String, Integer>();
        this.cachedResourceTextures = new HashMap<String, Integer>();
        this.gson = new Gson();
        this.resetResources();
        this.entityStringBuilder = new StringBuilder();
        this.defaultModelConfig = new EntityIconModelConfig();
    }
    
    public <T extends Entity> int getEntityHeadTexture(final T entity, final Framebuffer defaultFramebuffer, final MinimapRendererHelper helper, final float scale, final boolean[] spriteBased, final boolean debug, final boolean debugEntityVariantIds) {
        final ResourceLocation entityId = EntityList.func_191301_a((Entity)entity);
        final EntityIconDefinition iconDefinition = this.iconDefinitions.get(entityId);
        final RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
        final Render<? super T> entityRenderer = (Render<? super T>)renderManager.func_78713_a((Entity)entity);
        final StringBuilder entityStringBuilder = this.entityStringBuilder;
        entityStringBuilder.setLength(0);
        boolean variantIdAppended = false;
        if (iconDefinition != null) {
            final Method variantIdBuilderMethod = iconDefinition.getVariantIdBuilderMethod();
            if (variantIdBuilderMethod != null) {
                try {
                    variantIdBuilderMethod.invoke(null, entityStringBuilder, entityRenderer, entity);
                    variantIdAppended = true;
                }
                catch (final Exception e) {
                    System.out.println("Exception while using the variant builder ID method " + iconDefinition.getVariantIdBuilderMethodString() + " defined for " + entityId);
                    e.printStackTrace();
                    iconDefinition.setVariantIdBuilderMethod(null);
                }
            }
            else {
                final Method variantOldIdMethod = iconDefinition.getOldVariantIdMethod();
                if (variantOldIdMethod != null) {
                    try {
                        final String entityVariantString = (String)variantOldIdMethod.invoke(null, entityRenderer, entity);
                        entityStringBuilder.append(entityVariantString);
                        variantIdAppended = true;
                    }
                    catch (final Exception e2) {
                        System.out.println("Exception while using the variant ID method " + iconDefinition.getOldVariantIdMethodString() + " defined for " + entityId);
                        e2.printStackTrace();
                        iconDefinition.setOldVariantIdMethod(null);
                    }
                }
            }
        }
        if (!variantIdAppended) {
            EntityIconDefinitions.buildVariantIdString(entityStringBuilder, entityRenderer, entity);
        }
        final String entityVariantString2 = entityStringBuilder.toString();
        entityStringBuilder.append("%").append(entityId);
        if (entity instanceof EntityLivingBase && !(entity instanceof EntityPlayer)) {
            final EntityLivingBase livingEntity = (EntityLivingBase)entity;
            final ItemStack headItemStack = livingEntity.func_184582_a(EntityEquipmentSlot.HEAD);
            if (headItemStack != null && headItemStack != ItemStack.field_190927_a) {
                entityStringBuilder.append("%").append(headItemStack.func_77973_b().getRegistryName());
            }
        }
        final String cacheKey = entityStringBuilder.toString();
        Integer cachedValue = this.cachedTextures.get(cacheKey);
        spriteBased[0] = false;
        if (cachedValue == null) {
            cachedValue = this.cachedResourceTextures.get(cacheKey);
            if (cachedValue == null) {
                if (debugEntityVariantIds) {
                    Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146227_a((ITextComponent)new TextComponentString(entityVariantString2));
                }
                String variantMapKey = entityVariantString2;
                ResourceLocation iconType;
                if (iconDefinition != null) {
                    iconType = iconDefinition.getVariantType(variantMapKey);
                    if (iconType == null) {
                        variantMapKey = "default";
                        iconType = iconDefinition.getVariantType(variantMapKey);
                    }
                }
                else {
                    iconType = EntityIconDefinition.MODEL_TYPE;
                }
                if (iconType == EntityIconDefinition.MODEL_TYPE) {
                    if (this.canPrerender) {
                        EntityIconModelConfig modelConfig = this.defaultModelConfig;
                        final EntityIconModelConfig variantModelConfig = (iconDefinition == null) ? null : iconDefinition.getModelConfig(variantMapKey);
                        if (variantModelConfig != null) {
                            modelConfig = variantModelConfig;
                        }
                        cachedValue = this.prerenderer.prerender(entityRenderer, entity, defaultFramebuffer, helper, scale, modelConfig, debug);
                        this.cachedTextures.put(cacheKey, cachedValue);
                        if (cachedValue != -1) {
                            this.canPrerender = false;
                        }
                    }
                    else {
                        cachedValue = -1;
                    }
                }
                else if (iconType == EntityIconDefinition.DOT_TYPE) {
                    cachedValue = -2;
                    this.cachedTextures.put(cacheKey, cachedValue);
                }
                else {
                    Minecraft.func_71410_x().func_110434_K().func_110577_a(iconType);
                    GL11.glTexParameteri(3553, 33085, 3);
                    GL11.glTexParameterf(3553, 33082, 0.0f);
                    GL11.glTexParameterf(3553, 33083, 3.0f);
                    GL11.glTexParameterf(3553, 34049, 0.0f);
                    GL11.glTexParameteri(3553, 10241, 9985);
                    GL11.glTexParameteri(3553, 10240, 9729);
                    GL11.glTexParameteri(3553, 10242, 33071);
                    GL11.glTexParameteri(3553, 10243, 33071);
                    this.prerenderer.generateMipmaps();
                    cachedValue = GL11.glGetInteger(32873);
                    this.cachedResourceTextures.put(cacheKey, cachedValue);
                    spriteBased[0] = true;
                }
            }
            else {
                spriteBased[0] = true;
            }
        }
        return cachedValue;
    }
    
    public void reset() {
        for (final Integer value : this.cachedTextures.values()) {
            if (value != null && value > 0) {
                GL11.glDeleteTextures((int)value);
            }
        }
        this.cachedTextures.clear();
        System.out.println("Entity icon manager reset!");
    }
    
    public void resetResources() {
        System.out.println("Reloading entity icon resources...");
        final Set<ResourceLocation> entityIds = ForgeRegistries.ENTITIES.getKeys();
        final Gson gson = this.gson;
        final int attempts = 5;
        int i = 0;
        while (i < attempts) {
            try {
                this.resetResourcesAttempt(gson, entityIds);
            }
            catch (final IOException ioe) {
                if (i == attempts - 1) {
                    throw new RuntimeException(ioe);
                }
                ++i;
                continue;
            }
            break;
        }
        System.out.println("Done!");
    }
    
    private void resetResourcesAttempt(final Gson gson, final Set<ResourceLocation> entityIds) throws IOException {
        this.cachedResourceTextures.clear();
        this.iconDefinitions.clear();
        for (final ResourceLocation id : entityIds) {
            InputStream resourceInput = null;
            BufferedReader reader = null;
            String entityDefinitionJson = null;
            try {
                IResource resource = null;
                try {
                    resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("xaerominimap", "entity/icon/definition/" + id.func_110624_b() + "/" + id.func_110623_a() + ".json"));
                }
                catch (final FileNotFoundException fnfe) {
                    continue;
                }
                if (resource == null) {
                    continue;
                }
                resourceInput = resource.func_110527_b();
                reader = new BufferedReader(new InputStreamReader(resourceInput));
                final StringBuilder stringBuilder = new StringBuilder();
                reader.lines().forEach(new Consumer<String>() {
                    @Override
                    public void accept(final String line) {
                        stringBuilder.append(line);
                        stringBuilder.append('\n');
                    }
                });
                entityDefinitionJson = stringBuilder.toString();
            }
            finally {
                if (reader != null) {
                    reader.close();
                }
                if (resourceInput != null) {
                    resourceInput.close();
                }
            }
            try {
                final EntityIconDefinition entityIconDefinition = (EntityIconDefinition)gson.fromJson(entityDefinitionJson, (Class)EntityIconDefinition.class);
                entityIconDefinition.onConstruct(id);
                this.iconDefinitions.put(id, entityIconDefinition);
            }
            catch (final JsonSyntaxException jse) {
                System.out.println("Json syntax exception when loading the entity icon definition for " + id + ".");
                jse.printStackTrace();
            }
        }
    }
    
    public void allowPrerender() {
        this.canPrerender = true;
    }
    
    public void onModelPartRenderDetection(final ModelRenderer modelRenderer) {
        this.prerenderer.onModelPartRenderDetection(modelRenderer);
    }
}
