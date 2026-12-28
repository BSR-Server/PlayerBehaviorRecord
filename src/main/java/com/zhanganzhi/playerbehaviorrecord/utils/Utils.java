package com.zhanganzhi.playerbehaviorrecord.utils;

import net.minecraft.server.level.ServerPlayer;

public class Utils {
    /**
     * Check if the player is a bot.
     *
     * @param serverPlayer the player to check.
     * @return true if the player is a bot, false otherwise.
     */
    public static boolean isBot(ServerPlayer serverPlayer) {
        return serverPlayer.connection.connection.getRemoteAddress() == null;
    }
}
