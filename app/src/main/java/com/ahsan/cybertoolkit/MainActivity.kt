package com.ahsan.cybertoolkit

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.*
import javax.net.ssl.HttpsURLConnection
import java.io.BufferedInputStream
import java.security.MessageDigest
import java.util.Locale
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

private val Bg = Color(0xFF080D0B)
private val Panel = Color(0xFF121B16)
private val Green = Color(0xFF9DF2AE)
private val Muted = Color(0xFF9BAAA0)
private val White = Color(0xFFEAF3EC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CyberApp() }
    }
}

@Composable
fun CyberApp() {
    var page by remember { mutableStateOf("Dashboard") }
    val pages = listOf("Dashboard", "Password Lab", "URL Analyzer", "File Hash", "DNS Lookup", "Website Check", "LAN Discovery", "Port Check", "Log Analyzer")
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Green, onPrimary = Bg,
        onBackground = White, onSurface = White, secondary = Muted
    )) {
        Column(Modifier.fillMaxSize().background(Bg)) {
            Column(Modifier.fillMaxWidth().background(Color(0xFF0D1510)).padding(18.dp)) {
                Text("AH CYBER TOOLKIT", color = Green, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
                Text("ANDROID EDITION  •  v1.0", color = Muted, fontSize = 10.sp)
            }
            Row(Modifier.fillMaxWidth().height(48.dp).horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp)) {
                pages.forEach { item ->
                    Text(item, color = if (page == item) Green else Muted,
                        modifier = Modifier.clickable { page = item }.padding(10.dp), fontSize = 12.sp,
                        fontWeight = if (page == item) FontWeight.Bold else FontWeight.Normal)
                }
            }
            when (page) {
                "Dashboard" -> Dashboard { page = it }
                "Password Lab" -> PasswordScreen()
                "URL Analyzer" -> UrlScreen()
                "File Hash" -> HashScreen()
                "DNS Lookup" -> DnsScreen()
                "Website Check" -> WebsiteScreen()
                "LAN Discovery" -> LanScreen()
                "Port Check" -> PortScreen()
                "Log Analyzer" -> LogScreen()
            }
        }
    }
}

@Composable
fun Page(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), content = content)
}
@Composable
fun Heading(title: String, subtitle: String) {
    Text(title, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, color = Green)
    Text(subtitle, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 5.dp, bottom = 16.dp))
}
@Composable
fun ToolCard(title: String, description: String, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(vertical = 5.dp).background(Panel, RoundedCornerShape(12.dp))
        .clickable { onClick() }.padding(16.dp)) {
        Text(title, color = Green, fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 5.dp))
    }
}
@Composable
fun Dashboard(open: (String) -> Unit) {
    Page {
        Heading("Security workspace.", "Your personal, on-device ethical security lab.")
        Text("TOOLS AVAILABLE  08     •     COST  ৳0     •     LOCAL-FIRST", color = Muted, fontSize = 10.sp)
        Spacer(Modifier.height(12.dp))
        ToolCard("01  Password Lab", "Estimate password strength locally.") { open("Password Lab") }
        ToolCard("02  URL Analyzer", "Inspect suspicious URL patterns; no site visit.") { open("URL Analyzer") }
        ToolCard("03  File Hash", "Generate SHA-256 and SHA-512 fingerprints.") { open("File Hash") }
        ToolCard("04  DNS Lookup", "Resolve a domain using the device network.") { open("DNS Lookup") }
        ToolCard("05  Website Check", "Read HTTPS response headers for a public site.") { open("Website Check") }
        ToolCard("06  LAN Discovery", "Find responsive devices on your own private /24 LAN.") { open("LAN Discovery") }
        ToolCard("07  Port Check", "Check a small set of ports on a private IP you own.") { open("Port Check") }
        ToolCard("08  Log Analyzer", "Find repeated failed-login and error patterns in pasted logs.") { open("Log Analyzer") }
        Spacer(Modifier.height(12.dp))
        Text("Use only on devices, networks and websites you own or are authorized to test.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun Field(label: String, value: String, onChange: (String) -> Unit, placeholder: String = "") {
    OutlinedTextField(value, onChange, Modifier.fillMaxWidth(), label = { Text(label) },
        placeholder = { Text(placeholder) }, singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Green, unfocusedBorderColor = Color(0xFF405047),
            focusedLabelColor = Green, cursorColor = Green
        ))
}
@Composable
fun Output(text: String) {
    if (text.isNotBlank()) Text(text, Modifier.fillMaxWidth().padding(top = 14.dp)
        .background(Panel, RoundedCornerShape(10.dp)).padding(14.dp), color = White, fontSize = 12.sp)
}
@Composable
fun ActionButton(label: String, onClick: () -> Unit) {
    Button(onClick, Modifier.fillMaxWidth().padding(top = 10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Bg)) { Text(label, fontWeight = FontWeight.Bold) }
}

@Composable
fun PasswordScreen() {
    var pw by remember { mutableStateOf("") }
    val pool = (if (pw.any { it.isLowerCase() }) 26 else 0) +
        (if (pw.any { it.isUpperCase() }) 26 else 0) +
        (if (pw.any { it.isDigit() }) 10 else 0) +
        (if (pw.any { !it.isLetterOrDigit() }) 32 else 0)
    val bits = if (pw.isNotEmpty() && pool > 0) (pw.length * (kotlin.math.ln(pool.toDouble()) / kotlin.math.ln(2.0))).toInt() else 0
    val rating = when { pw.length >= 14 && bits >= 75 -> "Strong"; pw.length >= 12 && bits >= 60 -> "Good"; pw.length >= 9 && bits >= 40 -> "Moderate"; pw.length >= 6 -> "Weak"; pw.isEmpty() -> "Not tested"; else -> "Very weak" }
    Page {
        Heading("Password Lab", "Local-only estimate. Password text is not sent over the network.")
        Field("Made-up sample password", pw, { pw = it }, "Do not enter a real password")
        Output("Strength: $rating\nEstimated entropy: $bits bits\nLength: ${pw.length}\n\nThis is an educational estimate, not a guarantee. Use a password manager and MFA.")
    }
}

private fun analyzeUrl(raw: String): String {
    val normalized = if (raw.contains("://")) raw else "https://$raw"
    val uri = runCatching { URI(normalized) }.getOrNull() ?: return "Invalid URL."
    val host = uri.host ?: return "Invalid hostname."
    val notes = mutableListOf<String>()
    var score = 0
    if (uri.scheme != "https") { notes += "WARNING: URL does not use HTTPS."; score += 25 }
    if (uri.rawAuthority?.contains("@") == true) { notes += "WARNING: @ in authority can disguise the destination."; score += 25 }
    if (host.length > 45 || host.count { it == '-' } >= 3) { notes += "Review: unusually long hostname or many hyphens."; score += 10 }
    if (host.startsWith("xn--") || host.contains(".xn--")) { notes += "Review: punycode domain; verify the spelling carefully."; score += 15 }
    if (uri.port != -1 && uri.port !in listOf(80, 443)) { notes += "Review: non-standard port ${uri.port}."; score += 10 }
    if (host.contains(Regex("login|verify|account|secure|update|wallet"))) { notes += "Review: hostname contains an account-related lure word."; score += 10 }
    if (notes.isEmpty()) notes += "No listed warning pattern detected."
    return "Host: $host\nCaution score: ${score.coerceAtMost(100)}/100\n" + notes.joinToString("\n") +
        "\n\nNot a phishing verdict. This check does not visit the website."
}
@Composable
fun UrlScreen() {
    var url by remember { mutableStateOf("") }; var result by remember { mutableStateOf("") }
    Page {
        Heading("URL Analyzer", "Offline URL structure checks. It does not open or scan the website.")
        Field("URL", url, { url = it }, "https://example.com")
        ActionButton("Analyze URL") { result = analyzeUrl(url.trim()) }
        Output(result)
    }
}

@Composable
fun HashScreen() {
    val context = LocalContext.current
    var result by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) {
            result = "Reading file..."
            scope.launch {
                result = withContext(Dispatchers.IO) {
                    try {
                        val md = MessageDigest.getInstance("SHA-256")
                        val md512 = MessageDigest.getInstance("SHA-512")
                        context.contentResolver.openInputStream(uri).use { input ->
                            val stream = BufferedInputStream(input ?: error("Cannot open file"))
                            val buffer = ByteArray(8192)
                            while (true) {
                                val n = stream.read(buffer); if (n < 0) break
                                md.update(buffer, 0, n); md512.update(buffer, 0, n)
                            }
                        }
                        "SHA-256:\n${md.digest().joinToString("") { "%02x".format(it) }}\n\nSHA-512:\n${md512.digest().joinToString("") { "%02x".format(it) }}\n\nFile was processed as a stream; the app did not save a copy."
                    } catch (e: Exception) { "Error: ${e.message}" }
                }
            }
        }
    }
    Page {
        Heading("File Hash", "Calculate file fingerprints without uploading the file.")
        ActionButton("Choose file and calculate hashes") { picker.launch(arrayOf("*/*")) }
        Output(result)
    }
}

@Composable
fun DnsScreen() {
    var domain by remember { mutableStateOf("") }; var result by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    Page {
        Heading("DNS Lookup", "Resolve a domain using your device's configured DNS.")
        Field("Domain", domain, { domain = it }, "example.com")
        ActionButton("Resolve DNS") {
            result = "Looking up..."
            scope.launch { result = withContext(Dispatchers.IO) {
                try {
                    val host = domain.trim().removePrefix("https://").removePrefix("http://").substringBefore("/")
                    InetAddress.getAllByName(host).joinToString("\n") { "${it.hostAddress} (${it.hostName})" }
                } catch (e: Exception) { "Lookup failed: ${e.message}" }
            } }
        }
        Output(result)
    }
}

@Composable
fun WebsiteScreen() {
    var url by remember { mutableStateOf("") }; var result by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    Page {
        Heading("Website Security", "Fetch HTTPS response headers. Test only sites you own or are authorized to assess.")
        Field("HTTPS URL", url, { url = it }, "https://example.com")
        ActionButton("Check HTTPS headers") {
            result = "Checking..."
            scope.launch { result = withContext(Dispatchers.IO) {
                try {
                    val normalized = if (url.startsWith("https://")) url else "https://$url"
                    val u = URI(normalized)
                    require(u.scheme == "https" && u.host != null) { "Only valid HTTPS URLs are allowed." }
                    val conn = (URL(normalized).openConnection() as HttpsURLConnection)
                    conn.requestMethod = "HEAD"; conn.connectTimeout = 6000; conn.readTimeout = 6000
                    conn.instanceFollowRedirects = false
                    val code = conn.responseCode
                    val names = listOf("Strict-Transport-Security", "Content-Security-Policy", "X-Content-Type-Options", "X-Frame-Options", "Referrer-Policy", "Permissions-Policy")
                    val lines = names.map { "$it: ${conn.getHeaderField(it) ?: "Not present"}" }
                    conn.disconnect()
                    "HTTP status: $code\n" + lines.joinToString("\n") +
                        "\n\nA missing header is not automatically exploitable. HEAD requests may be handled differently from GET."
                } catch (e: Exception) { "Check failed: ${e.message}" }
            } }
        }
        Output(result)
    }
}

private fun isPrivateV4(ip: String): Boolean {
    val parts = ip.split(".").mapNotNull { it.toIntOrNull() }
    if (parts.size != 4 || parts.any { it !in 0..255 }) return false
    return parts[0] == 10 || parts[0] == 192 && parts[1] == 168 ||
        parts[0] == 172 && parts[1] in 16..31
}
private fun localIpv4(): String? {
    val interfaces = NetworkInterface.getNetworkInterfaces() ?: return null
    for (ni in interfaces) {
        if (!ni.isUp || ni.isLoopback) continue
        for (addr in ni.inetAddresses) {
            val ip = addr.hostAddress ?: continue
            if (addr is Inet4Address && isPrivateV4(ip)) return ip
        }
    }
    return null
}
@Composable
fun LanScreen() {
    var result by remember { mutableStateOf("") }; var running by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Page {
        Heading("LAN Discovery", "Checks responsive hosts on your current private IPv4 /24 network only.")
        Text("Run only on your own Wi-Fi/LAN. This sends basic reachability probes to local addresses.", color = Muted, fontSize = 11.sp)
        ActionButton(if (running) "Scanning..." else "Discover local devices") {
            if (!running) {
                running = true; result = "Scanning private /24 subnet..."
                scope.launch { result = withContext(Dispatchers.IO) {
                    try {
                        val ip = localIpv4() ?: error("No private IPv4 address found. Connect to your own Wi-Fi.")
                        val prefix = ip.substringBeforeLast(".")
                        val pool = Executors.newFixedThreadPool(24)
                        val found = (1..254).mapNotNull { last ->
                            pool.submit<String?> {
                                val target = "$prefix.$last"
                                try { if (InetAddress.getByName(target).isReachable(450)) target else null }
                                catch (_: Exception) { null }
                            }
                        }.mapNotNull { runCatching { it.get(20, TimeUnit.SECONDS) }.getOrNull() }
                        pool.shutdownNow()
                        "Your phone: $ip\nResponsive devices (may not include every device):\n" +
                            (found.distinct().joinToString("\n").ifBlank { "No devices responded to reachability probes." })
                    } catch (e: Exception) { "Discovery failed: ${e.message}" }
                }; running = false }
            }
        }
        Output(result)
    }
}

@Composable
fun PortScreen() {
    var ip by remember { mutableStateOf("") }; var result by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    Page {
        Heading("Private IP Port Check", "Checks a small fixed list of common TCP ports on one private IPv4 address.")
        Field("Private IPv4 address", ip, { ip = it }, "192.168.1.10")
        Text("Allowed range: RFC1918 private IPv4 only. Do not enter public targets.", color = Muted, fontSize = 11.sp)
        ActionButton("Check selected ports") {
            result = "Checking..."
            scope.launch { result = withContext(Dispatchers.IO) {
                try {
                    require(isPrivateV4(ip.trim())) { "Enter a valid private IPv4 address (10/8, 172.16/12 or 192.168/16)." }
                    val ports = listOf(21, 22, 53, 80, 443, 445, 8080, 8443)
                    val lines = ports.map { port ->
                        val open = try { Socket().use { it.connect(InetSocketAddress(ip.trim(), port), 500); true } }
                            catch (_: Exception) { false }
                        "$port: ${if (open) "OPEN" else "closed / filtered"}"
                    }
                    "Target: ${ip.trim()}\n" + lines.joinToString("\n") +
                        "\n\nOnly a limited set of ports was checked. Closed/filtered are not distinguishable here."
                } catch (e: Exception) { "Check failed: ${e.message}" }
            } }
        }
        Output(result)
    }
}

@Composable
fun LogScreen() {
    var logs by remember { mutableStateOf("") }; var result by remember { mutableStateOf("") }
    Page {
        Heading("Log Analyzer", "Paste logs you are allowed to inspect. Analysis stays on-device.")
        OutlinedTextField(logs, { logs = it }, Modifier.fillMaxWidth().height(170.dp),
            label = { Text("Paste log text") }, colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Green))
        ActionButton("Analyze logs") {
            val lines = logs.lines()
            val failed = lines.count { it.contains("failed", true) || it.contains("denied", true) || it.contains("invalid password", true) }
            val errors = lines.count { it.contains("error", true) || it.contains("exception", true) }
            val ips = Regex("""\b(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\b""").findAll(logs).map { it.value }.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.take(10)
            result = "Lines: ${lines.size}\nPossible failed/denied events: $failed\nError/exception lines: $errors\n\nMost repeated IPv4 strings:\n" +
                ips.joinToString("\n") { "${it.key}: ${it.value}" }.ifBlank { "No IPv4 addresses found." } +
                "\n\nThis is a simple keyword counter, not a forensic verdict."
        }
        Output(result)
    }
}
