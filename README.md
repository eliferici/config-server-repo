# Spring Cloud Config Server, Eureka Server ve Mikroservis Entegrasyonu

Bu proje, **Java 17**, **Spring Boot 3.3.5** ve **Spring Cloud 2023.0.3 (Leyton)** kullanılarak oluşturulmuş çok modüllü (multi-module) bir Maven mikroservis projesidir.

## Proje Mimarisi ve Modüller

| Modül | Servis Adı (Eureka) | Port | Görevi |
| :--- | :--- | :---: | :--- |
| `eurekaServer` | `EUREKA-SERVER` | `8761` | Servis kayıt ve keşif sunucusu (Service Discovery) |
| `configServer` | `CONFIG-SERVER` | `8888` | GitHub üzerinden merkezi yapılandırma sunucusu |
| `bolumService` | `BOLUM-SERVICE` | `8081` | Config Server'dan ayar alan Bölüm mikroservisi |
| `isciService` | `ISCI-SERVICE` | `8082` | Config Server'dan ayar alan İşçi mikroservisi |

> **Not:** `bolumService` (8081) ve `isciService` (8082) portları, Eureka servis adları ve özel uygulama ayarları yerel proje dosyalarında sabit kodlanmamıştır; çalışma anında **Config Server** üzerinden GitHub'daki `config-server-repo` deposundan çekilir.

## Proje Klasör Yapısı

```text
configServer/
├── pom.xml                          # Çok modüllü ana Maven yapılandırması
├── README.md                        # Kurulum ve çalıştırma kılavuzu
├── config-server-repo/              # GitHub'a yüklenecek yapılandırma dosyaları
│   ├── bolumService.properties
│   └── isciService.properties
├── eurekaServer/                    # Eureka Discovery Server (Port 8761)
├── configServer/                    # Spring Cloud Config Server (Port 8888)
├── bolumService/                    # Bölüm Mikroservisi (Port 8081)
└── isciService/                     # İşçi Mikroservisi (Port 8082)
```

## GitHub Yapılandırma Deposu (`config-server-repo`) Kurulumu

1. GitHub hesabınızda `config-server-repo` adında **Public** bir repository oluşturun.
2. `config-server-repo/` klasöründeki `bolumService.properties` ve `isciService.properties` dosyalarını bu repository'nin ana dalına (`main`) yükleyin.
3. `configServer/src/main/resources/application.properties` dosyasında `spring.cloud.config.server.git.uri` değerini kendi GitHub repository adresinizle güncelleyin (veya `CONFIG_REPO_URI` ortam değişkenini tanımlayın).
4. Repository **Private** olacaksa kullanıcı adı ve Personal Access Token (PAT) bilgilerini asla kaynak koda yazmayın; `GITHUB_USERNAME` ve `GITHUB_TOKEN` ortam değişkenleri üzerinden tanımlayın.

## Servislerin Çalıştırılma Sırası

Servislerin birbirine bağımlılığı nedeniyle aşağıdaki sırayla başlatılması zorunludur:

1. **`eurekaServer` (Port 8761)**  
   İlk olarak Service Discovery sunucusu başlatılır.  
   Kontrol adresi: `http://localhost:8761`

2. **`configServer` (Port 8888)**  
   Eureka Server ayağa kalktıktan sonra başlatılır. GitHub'daki `config-server-repo` deposuna bağlanır ve kendini `CONFIG-SERVER` adıyla Eureka'ya kaydeder.  
   Kontrol adresleri:
   - `http://localhost:8888/bolumService/default`
   - `http://localhost:8888/isciService/default`

3. **`bolumService` (Port 8081)**  
   Config Server hazır olduktan sonra başlatılır. Yapılandırmasını `http://localhost:8888/bolumService/default` üzerinden çeker ve `BOLUM-SERVICE` adıyla Eureka'ya kaydeder.  
   Test adresleri:
   - `http://localhost:8081/api/bolumler/ayarlar`
   - `http://localhost:8081/api/bolumler`
   - `http://localhost:8081/api/bolumler/1`

4. **`isciService` (Port 8082)**  
   Config Server hazır olduktan sonra başlatılır. Yapılandırmasını `http://localhost:8888/isciService/default` üzerinden çeker ve `ISCI-SERVICE` adıyla Eureka'ya kaydeder.  
   Test adresleri:
   - `http://localhost:8082/api/isciler/ayarlar`
   - `http://localhost:8082/api/isciler`
   - `http://localhost:8082/api/isciler/1`

## IntelliJ IDEA ile Çalıştırma

1. IntelliJ IDEA'da **File → Open** menüsünden `C:\Users\erici\OneDrive\Masaüstü\configServer\pom.xml` dosyasını **Open as Project** olarak açın.
2. Sağdaki **Maven** panelinden **Reload All Maven Projects** düğmesine basın.
3. Proje SDK'sının **Java 17** olduğundan emin olun (**File → Project Structure → Project SDK**).
4. Aşağıdaki ana sınıfları sırayla **Run** ile çalıştırın:
   - `EurekaServerApplication`
   - `ConfigServerApplication`
   - `BolumServiceApplication`
   - `IsciServiceApplication`

## Komut Satırı (Maven) ile Derleme ve Çalıştırma

Tüm modülleri derlemek ve birim testlerini çalıştırmak için proje ana dizininde:

```powershell
.\mvnw.cmd clean package
```

Her servisi ayrı terminal pencerelerinde sırasıyla başlatmak için:

```powershell
# 1. Terminal
.\mvnw.cmd -pl eurekaServer spring-boot:run

# 2. Terminal
.\mvnw.cmd -pl configServer spring-boot:run

# 3. Terminal
.\mvnw.cmd -pl bolumService spring-boot:run

# 4. Terminal
.\mvnw.cmd -pl isciService spring-boot:run
```
