package com.renan_cavalcante.database_backup.service.remote;

import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import com.renan_cavalcante.database_backup.utils.SSHUtil;
import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.connection.channel.direct.Session;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SSHService {

    public void execute(Servidor servidor, String cmd) throws IOException {
        try (SSHClient c = SSHUtil.connect(servidor);
             Session s = c.startSession()) {

            Session.Command r = s.exec(cmd);
            r.join();
        }
    }

    public void download(Servidor servidor, String remotePath, String localPath) throws IOException {
        try (SSHClient client = SSHUtil.connect(servidor)) {
            client.newSFTPClient().get(remotePath, localPath);
        }
    }

    public Boolean deletaArquivo(String remotePath){
    return true;
    }
}
