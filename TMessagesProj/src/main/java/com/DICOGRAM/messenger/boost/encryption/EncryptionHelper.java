package com.DICOGRAM.messenger.boost.encryption;

import org.telegram.messenger.MessageObject;

public class EncryptionHelper {
    public static final String[] names = new String[] { "None" };

    public static boolean isEncrypted(CharSequence message) {
        return false;
    }

    public static boolean isEncrypted(MessageObject message, Object unused) {
        return false;
    }

    public static MessageObject decryptMessage(MessageObject messageObject,
            MessageObject.GroupedMessages groupedMessages) {
        return messageObject;
    }

    public static MessageObject decryptMessage(MessageObject messageObject) {
        return messageObject;
    }

    public static BaseEncryptor getEncryptorBy(long dialogId) {
        return new BaseEncryptor();
    }

    public static int getEncryptorTypeFor(long dialogId) {
        return 0;
    }

    public static void setEncryptorTypeFor(long dialogId, int type) {
    }

    public static void encryptMessage(String text, long dialogId, int type, Callback<String> callback) {
        callback.run(text);
    }

    public static void encryptMessage(String text, long dialogId, BaseEncryptor encryptor, Callback<String> callback) {
        callback.run(text);
    }

    public static String encryptMessage(String text, long dialogId, BaseEncryptor encryptor) {
        return text;
    }

    public interface Callback<T> {
        void run(T t);
    }
}
