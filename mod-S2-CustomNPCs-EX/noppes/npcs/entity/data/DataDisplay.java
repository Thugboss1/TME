// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.ModelPartConfig;
import noppes.npcs.ModelData;
import noppes.npcs.constants.EnumParts;
import noppes.npcs.entity.EntityCustomNpc;
import noppes.npcs.api.CustomNPCsException;
import com.google.common.collect.Iterables;
import com.mojang.authlib.properties.Property;
import noppes.npcs.util.ValueUtil;
import java.util.UUID;
import net.minecraft.util.StringUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.CustomNpcs;
import java.util.Random;
import net.minecraft.world.BossInfo;
import com.mojang.authlib.GameProfile;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.INPCDisplay;

public class DataDisplay implements INPCDisplay
{
    EntityNPCInterface npc;
    private String name;
    private String title;
    private int markovGeneratorId;
    private int markovGender;
    public byte skinType;
    private String url;
    public GameProfile playerProfile;
    private String texture;
    private String cloakTexture;
    private String glowTexture;
    private int visible;
    private int modelSize;
    private int showName;
    private int skinColor;
    private boolean disableLivingAnimation;
    private boolean noHitbox;
    private byte showBossBar;
    private BossInfo.Color bossColor;
    
    public DataDisplay(final EntityNPCInterface npc) {
        this.title = "";
        this.markovGeneratorId = 8;
        this.markovGender = 0;
        this.skinType = 0;
        this.url = "";
        this.texture = "customnpcs:textures/entity/humanmale/steve.png";
        this.cloakTexture = "";
        this.glowTexture = "";
        this.visible = 0;
        this.modelSize = 5;
        this.showName = 0;
        this.skinColor = 16777215;
        this.disableLivingAnimation = false;
        this.noHitbox = false;
        this.showBossBar = 0;
        this.bossColor = BossInfo.Color.PINK;
        this.npc = npc;
        this.markovGeneratorId = new Random().nextInt(CustomNpcs.MARKOV_GENERATOR.length - 1);
        this.name = this.getRandomName();
    }
    
    public String getRandomName() {
        return CustomNpcs.MARKOV_GENERATOR[this.markovGeneratorId].fetch(this.markovGender);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74778_a("Name", this.name);
        nbttagcompound.func_74768_a("MarkovGeneratorId", this.markovGeneratorId);
        nbttagcompound.func_74768_a("MarkovGender", this.markovGender);
        nbttagcompound.func_74778_a("Title", this.title);
        nbttagcompound.func_74778_a("SkinUrl", this.url);
        nbttagcompound.func_74778_a("Texture", this.texture);
        nbttagcompound.func_74778_a("CloakTexture", this.cloakTexture);
        nbttagcompound.func_74778_a("GlowTexture", this.glowTexture);
        nbttagcompound.func_74774_a("UsingSkinUrl", this.skinType);
        if (this.playerProfile != null) {
            final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
            NBTUtil.func_180708_a(nbttagcompound2, this.playerProfile);
            nbttagcompound.func_74782_a("SkinUsername", (NBTBase)nbttagcompound2);
        }
        nbttagcompound.func_74768_a("Size", this.modelSize);
        nbttagcompound.func_74768_a("ShowName", this.showName);
        nbttagcompound.func_74768_a("SkinColor", this.skinColor);
        nbttagcompound.func_74768_a("NpcVisible", this.visible);
        nbttagcompound.func_74757_a("NoLivingAnimation", this.disableLivingAnimation);
        nbttagcompound.func_74757_a("IsStatue", this.noHitbox);
        nbttagcompound.func_74774_a("BossBar", this.showBossBar);
        nbttagcompound.func_74768_a("BossColor", this.bossColor.ordinal());
        return nbttagcompound;
    }
    
    public void readToNBT(final NBTTagCompound nbttagcompound) {
        this.setName(nbttagcompound.func_74779_i("Name"));
        this.setMarkovGeneratorId(nbttagcompound.func_74762_e("MarkovGeneratorId"));
        this.setMarkovGender(nbttagcompound.func_74762_e("MarkovGender"));
        this.title = nbttagcompound.func_74779_i("Title");
        final int prevSkinType = this.skinType;
        final String prevTexture = this.texture;
        final String prevUrl = this.url;
        final String prevPlayer = this.getSkinPlayer();
        this.url = nbttagcompound.func_74779_i("SkinUrl");
        this.skinType = nbttagcompound.func_74771_c("UsingSkinUrl");
        this.texture = nbttagcompound.func_74779_i("Texture");
        this.cloakTexture = nbttagcompound.func_74779_i("CloakTexture");
        this.glowTexture = nbttagcompound.func_74779_i("GlowTexture");
        this.playerProfile = null;
        if (this.skinType == 1) {
            if (nbttagcompound.func_150297_b("SkinUsername", 10)) {
                this.playerProfile = NBTUtil.func_152459_a(nbttagcompound.func_74775_l("SkinUsername"));
            }
            else if (nbttagcompound.func_150297_b("SkinUsername", 8) && !StringUtils.func_151246_b(nbttagcompound.func_74779_i("SkinUsername"))) {
                this.playerProfile = new GameProfile((UUID)null, nbttagcompound.func_74779_i("SkinUsername"));
            }
            this.loadProfile();
        }
        this.modelSize = ValueUtil.CorrectInt(nbttagcompound.func_74762_e("Size"), 1, 30);
        this.showName = nbttagcompound.func_74762_e("ShowName");
        if (nbttagcompound.func_74764_b("SkinColor")) {
            this.skinColor = nbttagcompound.func_74762_e("SkinColor");
        }
        this.visible = nbttagcompound.func_74762_e("NpcVisible");
        this.disableLivingAnimation = nbttagcompound.func_74767_n("NoLivingAnimation");
        this.noHitbox = nbttagcompound.func_74767_n("IsStatue");
        this.setBossbar(nbttagcompound.func_74771_c("BossBar"));
        this.setBossColor(nbttagcompound.func_74762_e("BossColor"));
        if (prevSkinType != this.skinType || !this.texture.equals(prevTexture) || !this.url.equals(prevUrl) || !this.getSkinPlayer().equals(prevPlayer)) {
            this.npc.textureLocation = null;
        }
        this.npc.textureGlowLocation = null;
        this.npc.textureCloakLocation = null;
        this.npc.updateHitbox();
    }
    
    public void loadProfile() {
        if (this.playerProfile != null && !StringUtils.func_151246_b(this.playerProfile.getName()) && this.npc.func_184102_h() != null && (!this.playerProfile.isComplete() || !this.playerProfile.getProperties().containsKey((Object)"textures"))) {
            GameProfile gameprofile = this.npc.func_184102_h().func_152358_ax().func_152655_a(this.playerProfile.getName());
            if (gameprofile != null) {
                final Property property = (Property)Iterables.getFirst((Iterable)gameprofile.getProperties().get((Object)"textures"), (Object)null);
                if (property == null) {
                    gameprofile = this.npc.func_184102_h().func_147130_as().fillProfileProperties(gameprofile, true);
                }
                this.playerProfile = gameprofile;
            }
        }
    }
    
    public boolean showName() {
        return !this.npc.isKilled() && (this.showName == 0 || (this.showName == 2 && this.npc.isAttacking()));
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setName(final String name) {
        if (this.name.equals(name)) {
            return;
        }
        this.name = name;
        this.npc.bossInfo.func_186739_a(this.npc.func_145748_c_());
        this.npc.updateClient = true;
    }
    
    @Override
    public int getShowName() {
        return this.showName;
    }
    
    @Override
    public void setShowName(final int type) {
        if (type == this.showName) {
            return;
        }
        this.showName = ValueUtil.CorrectInt(type, 0, 2);
        this.npc.updateClient = true;
    }
    
    public int getMarkovGender() {
        return this.markovGender;
    }
    
    public void setMarkovGender(final int gender) {
        if (this.markovGender == gender) {
            return;
        }
        this.markovGender = ValueUtil.CorrectInt(gender, 0, 2);
    }
    
    public int getMarkovGeneratorId() {
        return this.markovGeneratorId;
    }
    
    public void setMarkovGeneratorId(final int id) {
        if (this.markovGeneratorId == id) {
            return;
        }
        this.markovGeneratorId = ValueUtil.CorrectInt(id, 0, CustomNpcs.MARKOV_GENERATOR.length - 1);
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public void setTitle(final String title) {
        if (this.title.equals(title)) {
            return;
        }
        this.title = title;
        this.npc.updateClient = true;
    }
    
    @Override
    public String getSkinUrl() {
        return this.url;
    }
    
    @Override
    public void setSkinUrl(final String url) {
        if (this.url.equals(url)) {
            return;
        }
        this.url = url;
        if (url.isEmpty()) {
            this.skinType = 0;
        }
        else {
            this.skinType = 2;
        }
        this.npc.updateClient = true;
    }
    
    @Override
    public String getSkinPlayer() {
        return (this.playerProfile == null) ? "" : this.playerProfile.getName();
    }
    
    @Override
    public void setSkinPlayer(final String name) {
        if (name == null || name.isEmpty()) {
            this.playerProfile = null;
            this.skinType = 0;
        }
        else {
            this.playerProfile = new GameProfile((UUID)null, name);
            this.skinType = 1;
        }
        this.npc.updateClient = true;
    }
    
    @Override
    public String getSkinTexture() {
        return this.texture;
    }
    
    @Override
    public void setSkinTexture(final String texture) {
        if (texture == null || this.texture.equals(texture)) {
            return;
        }
        this.texture = texture.toLowerCase();
        this.npc.textureLocation = null;
        this.skinType = 0;
        this.npc.updateClient = true;
    }
    
    @Override
    public String getOverlayTexture() {
        return this.glowTexture;
    }
    
    @Override
    public void setOverlayTexture(final String texture) {
        if (this.glowTexture.equals(texture)) {
            return;
        }
        this.glowTexture = texture;
        this.npc.textureGlowLocation = null;
        this.npc.updateClient = true;
    }
    
    @Override
    public String getCapeTexture() {
        return this.cloakTexture;
    }
    
    @Override
    public void setCapeTexture(final String texture) {
        if (this.cloakTexture.equals(texture)) {
            return;
        }
        this.cloakTexture = texture.toLowerCase();
        this.npc.textureCloakLocation = null;
        this.npc.updateClient = true;
    }
    
    @Override
    public boolean getHasLivingAnimation() {
        return !this.disableLivingAnimation;
    }
    
    @Override
    public void setHasLivingAnimation(final boolean enabled) {
        this.disableLivingAnimation = !enabled;
        this.npc.updateClient = true;
    }
    
    @Override
    public int getBossbar() {
        return this.showBossBar;
    }
    
    @Override
    public void setBossbar(final int type) {
        if (type == this.showBossBar) {
            return;
        }
        this.showBossBar = (byte)ValueUtil.CorrectInt(type, 0, 2);
        this.npc.bossInfo.func_186758_d(this.showBossBar == 1);
        this.npc.updateClient = true;
    }
    
    @Override
    public int getBossColor() {
        return this.bossColor.ordinal();
    }
    
    @Override
    public void setBossColor(final int color) {
        if (color < 0 || color >= BossInfo.Color.values().length) {
            throw new CustomNPCsException("Invalid Boss Color: " + color, new Object[0]);
        }
        this.bossColor = BossInfo.Color.values()[color];
        this.npc.bossInfo.func_186745_a(this.bossColor);
    }
    
    @Override
    public int getVisible() {
        return this.visible;
    }
    
    @Override
    public void setVisible(final int type) {
        if (type == this.visible) {
            return;
        }
        this.visible = ValueUtil.CorrectInt(type, 0, 2);
        this.npc.updateClient = true;
    }
    
    @Override
    public int getSize() {
        return this.modelSize;
    }
    
    @Override
    public void setSize(final int size) {
        if (this.modelSize == size) {
            return;
        }
        this.modelSize = ValueUtil.CorrectInt(size, 1, 30);
        this.npc.updateClient = true;
    }
    
    @Override
    public void setModelScale(final int part, final float x, final float y, final float z) {
        final ModelData modeldata = ((EntityCustomNpc)this.npc).modelData;
        ModelPartConfig model = null;
        if (part == 0) {
            model = modeldata.getPartConfig(EnumParts.HEAD);
        }
        else if (part == 1) {
            model = modeldata.getPartConfig(EnumParts.BODY);
        }
        else if (part == 2) {
            model = modeldata.getPartConfig(EnumParts.ARM_LEFT);
        }
        else if (part == 3) {
            model = modeldata.getPartConfig(EnumParts.ARM_RIGHT);
        }
        else if (part == 4) {
            model = modeldata.getPartConfig(EnumParts.LEG_LEFT);
        }
        else if (part == 5) {
            model = modeldata.getPartConfig(EnumParts.LEG_RIGHT);
        }
        if (model == null) {
            throw new CustomNPCsException("Unknown part: " + part, new Object[0]);
        }
        model.setScale(x, y, z);
        this.npc.updateClient = true;
    }
    
    @Override
    public float[] getModelScale(final int part) {
        final ModelData modeldata = ((EntityCustomNpc)this.npc).modelData;
        ModelPartConfig model = null;
        if (part == 0) {
            model = modeldata.getPartConfig(EnumParts.HEAD);
        }
        else if (part == 1) {
            model = modeldata.getPartConfig(EnumParts.BODY);
        }
        else if (part == 2) {
            model = modeldata.getPartConfig(EnumParts.ARM_LEFT);
        }
        else if (part == 3) {
            model = modeldata.getPartConfig(EnumParts.ARM_RIGHT);
        }
        else if (part == 4) {
            model = modeldata.getPartConfig(EnumParts.LEG_LEFT);
        }
        else if (part == 5) {
            model = modeldata.getPartConfig(EnumParts.LEG_RIGHT);
        }
        if (model == null) {
            throw new CustomNPCsException("Unknown part: " + part, new Object[0]);
        }
        return new float[] { model.scaleX, model.scaleY, model.scaleZ };
    }
    
    @Override
    public int getTint() {
        return this.skinColor;
    }
    
    @Override
    public void setTint(final int color) {
        if (color == this.skinColor) {
            return;
        }
        this.skinColor = color;
        this.npc.updateClient = true;
    }
    
    @Override
    public void setModel(final String id) {
        final ModelData modeldata = ((EntityCustomNpc)this.npc).modelData;
        if (id == null) {
            if (modeldata.entityClass == null) {
                return;
            }
            modeldata.entityClass = null;
            this.npc.updateClient = true;
        }
        else {
            final ResourceLocation resource = new ResourceLocation(id);
            final Entity entity = EntityList.func_188429_b(resource, this.npc.field_70170_p);
            if (entity == null) {
                throw new CustomNPCsException("Failed to create an entity from given id: " + id, new Object[0]);
            }
            modeldata.setEntityName(entity.getClass().getCanonicalName());
            this.npc.updateClient = true;
        }
    }
    
    @Override
    public String getModel() {
        final ModelData modeldata = ((EntityCustomNpc)this.npc).modelData;
        if (modeldata.entityClass == null) {
            return null;
        }
        final String name = modeldata.entityClass.getCanonicalName();
        for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
            final Class<? extends Entity> c = ent.getEntityClass();
            if (c.getCanonicalName().equals(name) && EntityLivingBase.class.isAssignableFrom(c)) {
                return ent.getRegistryName().toString();
            }
        }
        return null;
    }
    
    @Override
    public boolean getHasHitbox() {
        return !this.noHitbox;
    }
    
    @Override
    public void setHasHitbox(final boolean bo) {
        if (this.noHitbox != bo) {
            return;
        }
        this.noHitbox = !bo;
        this.npc.updateClient = true;
    }
}
