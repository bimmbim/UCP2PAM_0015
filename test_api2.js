const http = require('http');
const qs = require('querystring');

function request(method, path, body, token) {
  return new Promise((resolve, reject) => {
    const data = body ? JSON.stringify(body) : null;
    const options = { hostname: '127.0.0.1', port: 3000, path: path, method: method, headers: {} };
    if (data) { options.headers['Content-Type'] = 'application/json'; options.headers['Content-Length'] = Buffer.byteLength(data); }
    if (token) options.headers['Authorization'] = 'Bearer ' + token;
    const req = http.request(options, (res) => {
      let chunks = '';
      res.on('data', c => chunks += c);
      res.on('end', () => resolve({ status: res.statusCode, body: chunks }));
    });
    req.on('error', reject);
    if (data) req.write(data);
    req.end();
  });
}

async function main() {
  const uniq = Date.now();
  const email = 'searchtest' + uniq + '@mail.com';
  await request('POST', '/api/v1/auth/register', { username: 'searchtest' + uniq, email, password: 'password123' });
  const login = await request('POST', '/api/v1/auth/login', { email, password: 'password123' });
  const token = JSON.parse(login.body).token;

  const create = await request('POST', '/api/v1/hewan', { nama: 'Kambing Etawa ' + uniq, jenis: 'kambing', tanggal_lahir: null, harga: 3000000, status: 'tersedia' }, token);
  console.log('CREATE (tanggal_lahir null):', create.status, create.body);

  const searchPath = '/api/v1/hewan?' + qs.stringify({ search: 'Kambing Etawa ' + uniq });
  const search = await request('GET', searchPath, null, token);
  console.log('SEARCH:', search.status, search.body);

  const searchNone = await request('GET', '/api/v1/hewan?' + qs.stringify({ search: 'ZZZtidakada' }), null, token);
  console.log('SEARCH NO MATCH:', searchNone.status, searchNone.body);

  // Validation error test (harga negatif)
  const invalid = await request('POST', '/api/v1/hewan', { nama: '', jenis: '', harga: -5 }, token);
  console.log('VALIDATION ERROR:', invalid.status, invalid.body);

  // 404 test
  const notFound = await request('GET', '/api/v1/hewan/999999', null, token);
  console.log('NOT FOUND:', notFound.status, notFound.body);

  // Delete created
  const cId = JSON.parse(create.body).data.id;
  const del = await request('DELETE', '/api/v1/hewan/' + cId, null, token);
  console.log('DELETE:', del.status, del.body);
}
main().catch(e => console.error('FATAL:', e));
