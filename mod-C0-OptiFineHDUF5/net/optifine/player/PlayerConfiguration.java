// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

public class PlayerConfiguration
{
    private PlayerItemModel[] playerItemModels;
    private boolean initialized;
    
    public PlayerConfiguration() {
        this.playerItemModels = new PlayerItemModel[0];
        this.initialized = false;
    }
    
    public void renderPlayerItems(final bpx modelBiped, final bua player, final float scale, final float partialTicks) {
        if (!this.initialized) {
            return;
        }
        for (int i = 0; i < this.playerItemModels.length; ++i) {
            final PlayerItemModel model = this.playerItemModels[i];
            model.render(modelBiped, player, scale, partialTicks);
        }
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
    
    public void setInitialized(final boolean initialized) {
        this.initialized = initialized;
    }
    
    public PlayerItemModel[] getPlayerItemModels() {
        return this.playerItemModels;
    }
    
    public void addPlayerItemModel(final PlayerItemModel playerItemModel) {
        this.playerItemModels = (PlayerItemModel[])Config.addObjectToArray(this.playerItemModels, playerItemModel);
    }
}
