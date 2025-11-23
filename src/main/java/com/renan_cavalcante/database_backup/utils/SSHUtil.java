package com.renan_cavalcante.database_backup.utils;

import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.transport.verification.PromiscuousVerifier;

import java.io.IOException;

public class SSHUtil {

    public static SSHClient connect(Servidor servidor) throws IOException {
        SSHClient client = new SSHClient();

        client.addHostKeyVerifier(new PromiscuousVerifier());
        client.connect(servidor.getHost(), servidor.getPorta());
        client.authPassword(servidor.getUsuario(), servidor.getSenha());

        return client;
    }
}
